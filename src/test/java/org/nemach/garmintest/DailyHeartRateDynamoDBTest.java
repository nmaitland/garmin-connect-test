//package org.nemach.garmintest;
//
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//import java.util.List;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import com.amazonaws.client.builder.AwsClientBuilder.EndpointConfiguration;
//import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
//import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
//import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
//import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBQueryExpression;
//import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBScanExpression;
//
//@Test
//public class DailyHeartRateDynamoDBTest {
//
//	private DailyHeartRateJsonMixin testHeartRate;
//	
//	public DailyHeartRateDynamoDBTest() throws IOException {
//		String path = getClass().getClassLoader().getResource("dailyheartrate1.json").getPath();
//		testHeartRate = DailyHeartRateJsonMixin.mapper.readValue(new String(Files.readAllBytes(Paths.get(path))), DailyHeartRateJsonMixin.class);
//	}
//	
//	public void ConnectTest() {
//		
////		AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard()
////				.withEndpointConfiguration(new AwsClientBuilder.EndpointConfiguration(
////						"http://dynamodb.ap-southeast-1.amazonaws.com", "ap-southeast-1"))
////				.build();
////		AmazonDynamoDB ddbClient = AmazonDynamoDBClientBuilder.standard()
////				.withCredentials(new AWSCredentialsProvider())
////				.withRegion("us-west-2")
////				.build();
////		
////		
////		AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard().build();
//		
//		AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard()
////				.withRegion("us-east-2")
////				.withCredentials(new AWSStaticCredentialsProvider(awsCreds))
//				.withEndpointConfiguration(new EndpointConfiguration("http://localhost:4569", "eu-west-1"))
//				.build();
//
//		DynamoDBMapper mapper = new DynamoDBMapper(client);
//		mapper.save(testHeartRate);
//		
//		DailyHeartRateDynamoDB partitionKey = new DailyHeartRateDynamoDB();
//
//		partitionKey.setUserProfilePK(testHeartRate.getUserProfilePK());
//		partitionKey.setStartTimestampGMT("2019-05-24T22:00:00.0");
//		DynamoDBQueryExpression<DailyHeartRateDynamoDB> queryExpression = new DynamoDBQueryExpression<DailyHeartRateDynamoDB>()
//		    .withHashKeyValues(partitionKey);
//
//		DynamoDBScanExpression scan = new DynamoDBScanExpression();
////		List<DailyHeartRate> itemList = mapper.query(DailyHeartRate.class, queryExpression);
//		List<DailyHeartRateDynamoDB> itemList = mapper.scan(DailyHeartRateDynamoDB.class, scan);
//		Assert.assertEquals(itemList.size(), 1);
//		for (DailyHeartRateDynamoDB dhr : itemList) {
////			Assert.assertEquals(dhr.getEndTimestampGMTString(), testHeartRate.getEndTimestampGMTString());
//			Assert.assertEquals(dhr.getRestingHeartRate(), testHeartRate.getRestingHeartRate());
//			Assert.assertEquals(dhr.getMaxHeartRate(), testHeartRate.getMaxHeartRate());
//		}
//	}
//	
//}
