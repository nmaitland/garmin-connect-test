package org.nemach.garmintest.dynamodb;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

import org.nemach.garmintest.CollectorScheduler;
import org.nemach.garmintest.pojo.CollectorJobStatus.CollectionStatus;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBQueryExpression;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBScanExpression;
import com.amazonaws.services.dynamodbv2.model.AttributeValue;
import com.amazonaws.services.dynamodbv2.model.ComparisonOperator;
import com.amazonaws.services.dynamodbv2.model.Condition;

public class CollectorSchedulerDynamoDB implements CollectorScheduler {

	private static Logger LOGGER = Logger.getLogger(CollectorSchedulerDynamoDB.class.getName());
	
	private AmazonDynamoDB client;
	private Integer limit = 10;
	private Integer cleanupBatchSize = 1000;

	private CollectorSchedulerDynamoDB() { }
	
	public CollectorSchedulerDynamoDB(AmazonDynamoDB client) {
		this();
		this.client = client;
	}
	
	
	@Override
	public List<Instant> getNextDates(Integer profileId, String tableName) {

		CollectorJobStatusDynamoDB partitionKey = new CollectorJobStatusDynamoDB();
		partitionKey.setProfileId(profileId);
		partitionKey.setTableName(tableName);

		Condition rangeKey = new Condition();
		rangeKey.withComparisonOperator(ComparisonOperator.EQ)
				.withAttributeValueList(new AttributeValue().withS(CollectionStatus.WAITING.toString()));
		DynamoDBQueryExpression<CollectorJobStatusDynamoDB> queryExpression = new DynamoDBQueryExpression<CollectorJobStatusDynamoDB>()
				.withHashKeyValues(partitionKey)
				.withRangeKeyCondition("status", rangeKey)
				.withLimit(getLimit())
				.withConsistentRead(true);

		DynamoDBMapper mapper = new DynamoDBMapper(client);		
		List<CollectorJobStatusDynamoDB> itemList = mapper.query(CollectorJobStatusDynamoDB.class, queryExpression);

		// set new status on items in list
		List<Instant> collected = new ArrayList<>();
		Instant instant = Instant.now();
		Iterator<CollectorJobStatusDynamoDB> it = itemList.iterator();
		while(collected.size() < limit && it.hasNext()) {
			CollectorJobStatusDynamoDB status = it.next();
			status.setStatus(CollectionStatus.WORKING);
			status.setLastChange(instant);
			mapper.save(status);
			if (status.getLastChange().equals(instant)) {
				// if update worked then add to results
				collected.add(status.getDate());
			}
		}
		LOGGER.fine("Total items gathered: " + collected.size());
		return collected;
	}

	@Override 
	public Boolean resetOldActive(Duration maxAge) {
		Condition statusCondition = new Condition();
		statusCondition.withComparisonOperator(ComparisonOperator.EQ)
				.withAttributeValueList(new AttributeValue().withS(CollectionStatus.WORKING.toString()));
		Condition dateCondition = new Condition();
		dateCondition.withComparisonOperator(ComparisonOperator.LT)
				.withAttributeValueList(new AttributeValue().withS(Instant.now().minus(maxAge).toString()));
		
		DynamoDBScanExpression queryExpression = new DynamoDBScanExpression()
				.withFilterConditionEntry("status", statusCondition)
				.withFilterConditionEntry("date", dateCondition)
				.withConsistentRead(true);

		DynamoDBMapper mapper = new DynamoDBMapper(client);
		List<CollectorJobStatusDynamoDB> found = mapper.scan(CollectorJobStatusDynamoDB.class, queryExpression);
		Integer totalReset = 0;
		Instant instant = Instant.now();

		Iterator<CollectorJobStatusDynamoDB> it = found.iterator();
		while(totalReset < getCleanupBatchSize() && it.hasNext()) {
			CollectorJobStatusDynamoDB status = it.next();
			status.setStatus(CollectionStatus.WAITING);
			status.setLastChange(instant);
			mapper.save(status);
			if (status.getLastChange().equals(instant)) {
				// if update worked then add to count
				++totalReset;
			}
		}

		LOGGER.fine("Number of items reset: " + totalReset);
		return it.hasNext();
	}

	public Integer getLimit() {
		return limit;
	}


	public void setLimit(Integer limit) {
		this.limit = limit;
	}

	/**
	 * @return the cleanupBatchSize
	 */
	public Integer getCleanupBatchSize() {
		return cleanupBatchSize;
	}

	/**
	 * @param cleanupBatchSize the cleanupBatchSize to set
	 */
	public void setCleanupBatchSize(Integer cleanupBatchSize) {
		this.cleanupBatchSize = cleanupBatchSize;
	}

	/*
	 * Check that the table exists and is loaded...
	 */
	@Override
	public Boolean tableIsPresent(Integer profileId, String tableName) {
		CollectorJobStatusDynamoDB partitionKey = new CollectorJobStatusDynamoDB();
		partitionKey.setProfileId(profileId);
		partitionKey.setTableName(tableName);

		DynamoDBQueryExpression<CollectorJobStatusDynamoDB> queryExpression = new DynamoDBQueryExpression<CollectorJobStatusDynamoDB>()
				.withHashKeyValues(partitionKey)
				.withLimit(1);

		DynamoDBMapper mapper = new DynamoDBMapper(client);		
		List<CollectorJobStatusDynamoDB> itemList = mapper.query(CollectorJobStatusDynamoDB.class, queryExpression);

		return itemList.iterator().hasNext();
	}

	/*
	 * Check that the table exists and is loaded...
	 */
	@Override
	public void createTable(Integer profileId, String tableName, Instant startDate) {
		Boolean update = false;
		if (tableIsPresent(profileId, tableName)) {
			LOGGER.info("Updating table " + tableName + " for profileId" + profileId);
			update = true;
		}
		
		Instant nextDate = startDate;
		List<CollectorJobStatusDynamoDB> newStatuses = new ArrayList<>();
		DynamoDBMapper mapper = new DynamoDBMapper(client);
		Instant now = Instant.now();
		while (nextDate.isBefore(now)) {
			CollectorJobStatusDynamoDB newStatus = new CollectorJobStatusDynamoDB();
			newStatus.setDate(nextDate);
			newStatus.setTableName(tableName);
			newStatus.setProfileId(profileId);
			newStatus.setStatus(CollectionStatus.WAITING);
			newStatuses.add(newStatus);
			nextDate = nextDate.plus(1, ChronoUnit.DAYS);
		}
		if (update) {
			for(CollectorJobStatusDynamoDB status : newStatuses) {
				mapper.save(status);
			}
		}
		else {
			// defaults to CLOBBER
			mapper.batchSave(newStatuses);
		}
	}
	
}
