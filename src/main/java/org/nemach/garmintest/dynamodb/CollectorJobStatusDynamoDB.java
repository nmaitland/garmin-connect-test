package org.nemach.garmintest.dynamodb;

import java.time.Instant;

import org.nemach.garmintest.pojo.CollectorJobStatus;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBRangeKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTable;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTypeConverted;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTypeConvertedEnum;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBVersionAttribute;

@DynamoDBTable(tableName = "CollectorJobStatus")
public class CollectorJobStatusDynamoDB extends CollectorJobStatus {

    private Long version;

//	@DynamoDBHashKey
//	public String getPrimaryKey() {
//		return getProfileId().toString() + getTableName();
//	}

	/**
	 * @return the profileId
	 */
	@DynamoDBHashKey
	public Integer getProfileId() {
		return profileId;
	}


	/**
	 * @return the tableName
	 */
	@DynamoDBHashKey
	public String getTableName() {
		return tableName;
	}

	/**
	 * @return the date
	 */
	@DynamoDBRangeKey
	@DynamoDBTypeConverted(converter = InstantToStringDynamoDBConverter.class)
	public Instant getDate() {
		return date;
	}

	/**
	 * @return the status
	 */
	@DynamoDBTypeConvertedEnum
	public CollectionStatus getStatus() {
		return status;
	}

	/**
	 * @return the lastChange
	 */
	public Instant getLastChange() {
		return lastChange;
	}
	
    @DynamoDBVersionAttribute
	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}
	
}