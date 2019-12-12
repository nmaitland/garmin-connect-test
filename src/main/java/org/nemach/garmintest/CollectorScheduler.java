package org.nemach.garmintest;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.nemach.garmintest.dynamodb.CollectorJobStatusDynamoDB;

public interface CollectorScheduler {

	List<CollectorJobStatusDynamoDB> getNextDates(Integer profileId, String tableName);
	Boolean resetOldActive(Duration maxAge);
	Boolean tableIsPresent(Integer profileId, String tableName);
	void createTable(Integer profileId, String tableName, Instant startDate);

}
