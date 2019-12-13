package org.nemach.garmintest.dynamodb;

import java.util.Arrays;
import java.util.List;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.model.AttributeDefinition;
import com.amazonaws.services.dynamodbv2.model.KeySchemaElement;
import com.amazonaws.services.dynamodbv2.model.KeyType;
import com.amazonaws.services.dynamodbv2.model.ScalarAttributeType;

public class DynamoDBCreatorCollectorJobStatus extends DynamoDBCreatorBase {

	public DynamoDBCreatorCollectorJobStatus(AmazonDynamoDB client) {
		super(client, "CollectorJobStatus");
	}

	@Override
	protected List<KeySchemaElement> getKeys() {
		List<KeySchemaElement> keys = Arrays.asList(
				new KeySchemaElement("primaryKey", KeyType.HASH),
				new KeySchemaElement("date", KeyType.RANGE));
		return keys;
	}

	@Override
	protected List<AttributeDefinition> getAttributes() {
		List<AttributeDefinition> attributes = Arrays.asList(
				new AttributeDefinition("primaryKey", ScalarAttributeType.S),
				new AttributeDefinition("date", ScalarAttributeType.S));
		return attributes;
	}

}
