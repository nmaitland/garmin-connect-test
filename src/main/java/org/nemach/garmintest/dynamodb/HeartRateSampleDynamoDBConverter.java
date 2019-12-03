package org.nemach.garmintest.dynamodb;

import java.util.List;

import org.nemach.garmintest.json.Java8ObjectMapper;
import org.nemach.garmintest.pojo.HeartRateSample;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTypeConverter;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class HeartRateSampleDynamoDBConverter implements DynamoDBTypeConverter<String, List<HeartRateSample>> {

	@Override
	public String convert(final List<HeartRateSample> samples) {
		ObjectMapper mapper = new Java8ObjectMapper();
		try {
			String string = mapper.writeValueAsString(samples);
			return string;
		} catch (JsonProcessingException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public List<HeartRateSample> unconvert(final String json) {
		ObjectMapper mapper = new Java8ObjectMapper();
		try {
			List<HeartRateSample> hrs = mapper.readValue(json, new TypeReference<List<HeartRateSample>>(){});
			return hrs;
		} catch (JsonProcessingException e) {
			throw new RuntimeException(e);
		}
	}
}