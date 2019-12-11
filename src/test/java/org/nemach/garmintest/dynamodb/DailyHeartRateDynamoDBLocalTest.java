package org.nemach.garmintest.dynamodb;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.nemach.garmintest.json.DailyHeartRateJsonFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.amazonaws.client.builder.AwsClientBuilder.EndpointConfiguration;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBQueryExpression;
import com.amazonaws.services.dynamodbv2.model.AttributeValue;
import com.amazonaws.services.dynamodbv2.model.ComparisonOperator;
import com.amazonaws.services.dynamodbv2.model.Condition;

@Test(enabled = false)
public class DailyHeartRateDynamoDBLocalTest {

	private DailyHeartRateDynamoDB testHeartRate = new DailyHeartRateDynamoDB();

	public DailyHeartRateDynamoDBLocalTest() throws IOException, URISyntaxException {
		URL path = getClass().getClassLoader().getResource("dailyheartrate3.json");
		String heartRateExample = new String(Files.readAllBytes(Paths.get(path.toURI())));
		DailyHeartRateJsonFactory.decodeDailyHeartRate(heartRateExample, testHeartRate);
	}

	public void testDynamoDBLoadLocal() throws IOException {

		AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard()
				.withEndpointConfiguration(new EndpointConfiguration("http://localhost:4569", "eu-east-2")).build();

		DynamoDBMapper mapper = new DynamoDBMapper(client);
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
