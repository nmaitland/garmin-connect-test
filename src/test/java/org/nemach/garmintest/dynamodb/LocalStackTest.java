package org.nemach.garmintest.dynamodb;

import org.nemach.garmintest.dynamodb.LocalStackContainerLatest.ServiceLatest;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.amazonaws.services.sqs.AmazonSQS;
import com.amazonaws.services.sqs.AmazonSQSClient;


@Test
public class LocalStackTest {

	public static LocalStackContainerLatest localstack = new LocalStackContainerLatest().withServices(ServiceLatest.SQS);

	@BeforeClass
	public void start() throws Throwable {
	  localstack.before();
	}

	@AfterClass
	public void stop() {
	  localstack.after();
	}
	
	public void testQueueCreated() {
		final AmazonSQS sqs = AmazonSQSClient.builder()
				.withEndpointConfiguration(localstack.getEndpointConfiguration(ServiceLatest.SQS))
				.withCredentials(localstack.getDefaultCredentialsProvider()).build();
		String mainQueueURL = sqs.createQueue("Main").getQueueUrl();
		Assert.assertTrue(sqs.listQueues().getQueueUrls().contains(mainQueueURL));
	}

}