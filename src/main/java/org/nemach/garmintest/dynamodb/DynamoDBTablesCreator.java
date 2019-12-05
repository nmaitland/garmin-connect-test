package org.nemach.garmintest.dynamodb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.document.DynamoDB;
import com.amazonaws.services.dynamodbv2.document.Table;
import com.amazonaws.services.dynamodbv2.model.AttributeDefinition;
import com.amazonaws.services.dynamodbv2.model.CreateTableRequest;
import com.amazonaws.services.dynamodbv2.model.GlobalSecondaryIndex;
import com.amazonaws.services.dynamodbv2.model.KeySchemaElement;
import com.amazonaws.services.dynamodbv2.model.KeyType;
import com.amazonaws.services.dynamodbv2.model.Projection;
import com.amazonaws.services.dynamodbv2.model.ProjectionType;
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

		List<KeySchemaElement> keys = Arrays.asList(
				new KeySchemaElement("userId", KeyType.HASH),
				new KeySchemaElement("startTimestampGMT", KeyType.RANGE));
		List<AttributeDefinition> attributes = Arrays.asList(
				new AttributeDefinition("userId", ScalarAttributeType.N),
				new AttributeDefinition("startTimestampGMT", ScalarAttributeType.S));

		Table table = dynamoDB.createTable(tableName, keys, attributes, new ProvisionedThroughput(10L, 10L));
		table.waitForActive();

	}

	public void createCollectorJobStatus() throws Exception {

		String tableName = "CollectorJobStatus";

		List<KeySchemaElement> keys = Arrays.asList(
				new KeySchemaElement("primaryKey", KeyType.HASH),
				new KeySchemaElement("status", KeyType.RANGE));
		List<AttributeDefinition> attributes = Arrays.asList(
				new AttributeDefinition("primaryKey", ScalarAttributeType.N),
				new AttributeDefinition("status", ScalarAttributeType.S),
				new AttributeDefinition("date", ScalarAttributeType.S));

		// GSI used to get statuses for a user sorted by date 
		GlobalSecondaryIndex dateIndex = new GlobalSecondaryIndex()
			    .withIndexName("dateIndex")
			    .withProvisionedThroughput(new ProvisionedThroughput()
			        .withReadCapacityUnits((long) 10)
			        .withWriteCapacityUnits((long) 10))
			        .withProjection(new Projection().withProjectionType(ProjectionType.ALL));

		ArrayList<KeySchemaElement> indexKeySchema = new ArrayList<KeySchemaElement>();
		indexKeySchema.add(new KeySchemaElement()
		    .withAttributeName("primaryKey")
		    .withKeyType(KeyType.HASH));
		indexKeySchema.add(new KeySchemaElement()
		    .withAttributeName("date")
		    .withKeyType(KeyType.RANGE));

		dateIndex.setKeySchema(indexKeySchema);

		CreateTableRequest req = new CreateTableRequest()
				.withTableName(tableName)
				.withKeySchema(keys)
				.withAttributeDefinitions(attributes)
				.withProvisionedThroughput(new ProvisionedThroughput(10L, 10L))
				.withGlobalSecondaryIndexes(dateIndex);
		Table table = dynamoDB.createTable(req);
		table.waitForActive();
	}

}
