//package org.nemach.garmintest;
//
//import static org.testcontainers.containers.localstack.LocalStackContainer.Service.SQS;
//
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import com.amazonaws.services.sqs.AmazonSQS;
//import com.amazonaws.services.sqs.AmazonSQSClient;
//
//@Test
//public class LocalStackTest {
//
//	public static LocalStackContainer localstack = new LocalStackContainer().withServices(SQS);
//
//	@Test
//	public void testQueueCreated() {
//		final AmazonSQS sqs = AmazonSQSClient.builder()
//				.withEndpointConfiguration(localstack.getEndpointConfiguration(SQS))
//				.withCredentials(localstack.getDefaultCredentialsProvider()).build();
//		String mainQueueURL = sqs.createQueue("Main").getQueueUrl();
//		Assert.assertTrue(sqs.listQueues().getQueueUrls().contains(mainQueueURL));
//	}
//
//}