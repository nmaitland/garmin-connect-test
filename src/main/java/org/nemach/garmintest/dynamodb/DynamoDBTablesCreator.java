package org.nemach.garmintest.dynamodb;

import java.util.Arrays;
import java.util.List;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.document.DynamoDB;
import com.amazonaws.services.dynamodbv2.document.Table;
import com.amazonaws.services.dynamodbv2.model.AttributeDefinition;
import com.amazonaws.services.dynamodbv2.model.KeySchemaElement;
import com.amazonaws.services.dynamodbv2.model.KeyType;
import com.amazonaws.services.dynamodbv2.model.ProvisionedThroughput;
import com.amazonaws.services.dynamodbv2.model.ScalarAttributeType;

public class DynamoDBTablesCreator {

	private DynamoDB dynamoDB;

	private DynamoDBTablesCreator() {
	}

	public DynamoDBTablesCreator(AmazonDynamoDB client) {
		this();
		this.dynamoDB = new DynamoDB(client);
	}

	public void createDailyHeartRate() throws Exception {

		String tableName = "DailyHeartRate";

		try {
			List<KeySchemaElement> keys = Arrays.asList(
					new KeySchemaElement("userId", KeyType.HASH),
					new KeySchemaElement("startTimestampGMT", KeyType.RANGE));
			List<AttributeDefinition> attributes = Arrays.asList(
					new AttributeDefinition("userId", ScalarAttributeType.N),
					new AttributeDefinition("startTimestampGMT", ScalarAttributeType.S));

			Table table = dynamoDB.createTable(tableName, keys, attributes, new ProvisionedThroughput(10L, 10L));
			table.waitForActive();

		} catch (Exception e) {
			System.err.println("Unable to create table: ");
			System.err.println(e.getMessage());
		}
	}
}
