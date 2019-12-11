package org.nemach.garmintest.dynamodb;

import java.time.Instant;
import java.util.List;

import org.nemach.garmintest.pojo.DailyHeartRate;
import org.nemach.garmintest.pojo.HeartRateSample;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBRangeKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTable;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTypeConverted;

@DynamoDBTable(tableName = "DailyHeartRate")
public class DailyHeartRateDynamoDB extends DailyHeartRate {

	/**
	 * @return the userProfilePK
	 */
	@DynamoDBHashKey
	public Integer getProfileId() {
		return super.getProfileId();
	}

	@DynamoDBRangeKey
	@DynamoDBTypeConverted(converter = InstantToStringDynamoDBConverter.class)
	public Instant getStartTimestampGMT() {
		return super.getStartTimestampGMT();
	}

	@DynamoDBTypeConverted(converter = InstantToStringDynamoDBConverter.class)
	public Instant getEndTimestampGMT() {
		return super.getEndTimestampGMT();
	}

	@DynamoDBTypeConverted(converter = InstantToStringDynamoDBConverter.class)
	public Instant getStartTimestampLocal() {
		return super.getStartTimestampLocal();
	}

	@DynamoDBTypeConverted(converter = InstantToStringDynamoDBConverter.class)
	public Instant getEndTimestampLocal() {
		return super.getEndTimestampLocal();
	}

	public Integer getMaxHeartRate() {
		return super.getMaxHeartRate();
	}

	public Integer getMinHeartRate() {
		return super.getMinHeartRate();
	}

	public Integer getRestingHeartRate() {
		return super.getRestingHeartRate();
	}

	public Integer getLastSevenDaysAvgRestingHeartRate() {
		return super.getLastSevenDaysAvgRestingHeartRate();
	}

	public String getCalendarDate() {
		return super.getCalendarDate();
	}

	@DynamoDBTypeConverted(converter = HeartRateSampleDynamoDBConverter.class)
	public List<HeartRateSample> getHeartrateSamples() {
		return super.getHeartrateSamples();
	}
}