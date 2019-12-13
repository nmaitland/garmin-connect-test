package org.nemach.garmintest.dynamodb;

import java.util.Arrays;
import java.util.List;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.model.AttributeDefinition;
import com.amazonaws.services.dynamodbv2.model.KeySchemaElement;
import com.amazonaws.services.dynamodbv2.model.KeyType;
import com.amazonaws.services.dynamodbv2.model.ScalarAttributeType;

public class DynamoDBCreatorDailyHeartRate extends DynamoDBCreatorBase {

	public DynamoDBCreatorDailyHeartRate(AmazonDynamoDB client) {
		super(client, "DailyHeartRate");
	}

	@Override
	protected List<KeySchemaElement> getKeys() {
		List<KeySchemaElement> keys = Arrays.asList(
				new KeySchemaElement("profileId", KeyType.HASH),
				new KeySchemaElement("startTimestampGMT", KeyType.RANGE));
		return keys;
	}

	@Override
	protected List<AttributeDefinition> getAttributes() {
		List<AttributeDefinition> attributes = Arrays.asList(
				new AttributeDefinition("profileId", ScalarAttributeType.N),
				new AttributeDefinition("startTimestampGMT", ScalarAttributeType.S));
		return attributes;
	}

}
