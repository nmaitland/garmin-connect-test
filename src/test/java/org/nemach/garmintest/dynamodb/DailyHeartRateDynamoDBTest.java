package org.nemach.garmintest.dynamodb;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.nemach.garmintest.dynamodb.DailyHeartRateDynamoDB;
import org.nemach.garmintest.dynamodb.LocalStackContainerLatest.ServiceLatest;
import org.nemach.garmintest.json.DailyHeartRateJsonFactory;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBQueryExpression;
import com.amazonaws.services.dynamodbv2.model.AttributeValue;
import com.amazonaws.services.dynamodbv2.model.ComparisonOperator;
import com.amazonaws.services.dynamodbv2.model.Condition;

@Test
public class DailyHeartRateDynamoDBTest {

	public static LocalStackContainerLatest localstack = new LocalStackContainerLatest().withServices(ServiceLatest.DYNAMODB);

	@BeforeClass
	public void start() throws Throwable {
	  localstack.before();
	}

	@AfterClass
	public void stop() {
	  localstack.after();
	}
	
	public DailyHeartRateDynamoDB getTestDHR() throws IOException, URISyntaxException {
		URL path = getClass().getClassLoader().getResource("dailyheartrate3.json");
		String heartRateExample = new String(Files.readAllBytes(Paths.get(path.toURI())));
		DailyHeartRateDynamoDB testHeartRate = new DailyHeartRateDynamoDB();
		DailyHeartRateJsonFactory.decodeDailyHeartRate(heartRateExample, testHeartRate);
		return testHeartRate;
	}

	@Test
	public void testDynamoDBLoadLocalStack() throws Exception {
		AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard()
			.withEndpointConfiguration(localstack.getEndpointConfiguration(ServiceLatest.DYNAMODB))
			.withCredentials(localstack.getDefaultCredentialsProvider()).build();

		DynamoDBTablesCreator c = new DynamoDBTablesCreator(client);
		c.createDailyHeartRate();
		c.createCollectorJobStatus();
		
		DynamoDBMapper mapper = new DynamoDBMapper(client);
		DailyHeartRateDynamoDB testHeartRate = getTestDHR();
		mapper.save(testHeartRate);

		DailyHeartRateDynamoDB partitionKey = new DailyHeartRateDynamoDB();
		partitionKey.setProfileId(testHeartRate.getProfileId());

		Condition rangeKey = new Condition();
		rangeKey.withComparisonOperator(ComparisonOperator.EQ)
				.withAttributeValueList(new AttributeValue().withS(testHeartRate.getStartTimestampGMT().toString()));
		DynamoDBQueryExpression<DailyHeartRateDynamoDB> queryExpression = new DynamoDBQueryExpression<DailyHeartRateDynamoDB>()
				.withHashKeyValues(partitionKey).withRangeKeyCondition("startTimestampGMT", rangeKey);
		List<DailyHeartRateDynamoDB> itemList = mapper.query(DailyHeartRateDynamoDB.class, queryExpression);

		Assert.assertEquals(itemList.size(), 1);
		for (DailyHeartRateDynamoDB dhr : itemList) {
			Assert.assertEquals(dhr.getEndTimestampGMT(), testHeartRate.getEndTimestampGMT());
			Assert.assertEquals(dhr.getRestingHeartRate(), testHeartRate.getRestingHeartRate());
			Assert.assertEquals(dhr.getMaxHeartRate(), testHeartRate.getMaxHeartRate());
			Assert.assertEquals(dhr.getHeartrateSamples().size(), testHeartRate.getHeartrateSamples().size());
		}
	}

}
