package org.nemach.garmintest.dynamodb;

import java.time.Instant;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTypeConverter;

public class InstantToStringDynamoDBConverter implements DynamoDBTypeConverter<String, Instant> {

	@Override
	public String convert(final Instant instant) {
		return instant.toString();
	}

	@Override
	public Instant unconvert(final String string) {
		return Instant.parse(string);
	}
}
