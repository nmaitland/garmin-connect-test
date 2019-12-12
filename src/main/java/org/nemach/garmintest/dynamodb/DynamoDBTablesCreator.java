package org.nemach.garmintest.dynamodb;

import java.util.Arrays;
import java.util.List;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.document.DynamoDB;
import com.amazonaws.services.dynamodbv2.document.Table;
import com.amazonaws.services.dynamodbv2.model.AttributeDefinition;
import com.amazonaws.services.dynamodbv2.model.CreateTableRequest;
import com.amazonaws.services.dynamodbv2.model.KeySchemaElement;
import com.amazonaws.services.dynamodbv2.model.KeyType;
import com.amazonaws.services.dynamodbv2.model.ProvisionedThroughput;
import com.amazonaws.services.dynamodbv2.model.ResourceNotFoundException;
import com.amazonaws.services.dynamodbv2.model.ScalarAttributeType;

public class DynamoDBTablesCreator {

	private DynamoDB dynamoDB;

	public DynamoDBTablesCreator(AmazonDynamoDB client) {
		this.dynamoDB = new DynamoDB(client);
	}

	public Boolean dailyHeartRateExists() {
        try {
        	dynamoDB.getTable("DailyHeartRate").describe().getTableStatus();
        	return true;
        } catch (ResourceNotFoundException e) {
        	return false;
        }
	}
	
	public Boolean dropDailyHeartRate() throws InterruptedException {
		if (collectorJobStatusExists()) {
			Table table = dynamoDB.getTable("DailyHeartRate");
			table.delete();
			table.waitForDelete();
			return true;
		}
		return false;
	}
	
	public void createDailyHeartRate() throws Exception {

		String tableName = "DailyHeartRate";

		List<KeySchemaElement> keys = Arrays.asList(
				new KeySchemaElement("profileId", KeyType.HASH),
				new KeySchemaElement("startTimestampGMT", KeyType.RANGE));
		List<AttributeDefinition> attributes = Arrays.asList(
				new AttributeDefinition("profileId", ScalarAttributeType.N),
				new AttributeDefinition("startTimestampGMT", ScalarAttributeType.S));

		Table table = dynamoDB.createTable(tableName, keys, attributes, new ProvisionedThroughput(10L, 10L));
		table.waitForActive();

	}

	public Boolean collectorJobStatusExists() {
        try {
        	dynamoDB.getTable("CollectorJobStatus").describe().getTableStatus();
        	return true;
        } catch (ResourceNotFoundException e) {
        	return false;
        }
	}
	
	public Boolean dropCollectorStatus() throws InterruptedException {
		if (collectorJobStatusExists()) {
			Table table = dynamoDB.getTable("CollectorJobStatus");
			table.delete();
			table.waitForDelete();
			return true;
		}
		return false;
	}
	
	public void createCollectorJobStatus() throws Exception {

		String tableName = "CollectorJobStatus";

		List<KeySchemaElement> keys = Arrays.asList(
				new KeySchemaElement("primaryKey", KeyType.HASH),
				new KeySchemaElement("date", KeyType.RANGE));
		List<AttributeDefinition> attributes = Arrays.asList(
				new AttributeDefinition("primaryKey", ScalarAttributeType.S),
				new AttributeDefinition("date", ScalarAttributeType.S));

		CreateTableRequest req = new CreateTableRequest()
				.withTableName(tableName)
				.withKeySchema(keys)
				.withAttributeDefinitions(attributes)
				.withProvisionedThroughput(new ProvisionedThroughput(10L, 10L));
		Table table = dynamoDB.createTable(req);
		table.waitForActive();
	}

}
