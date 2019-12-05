package org.nemach.garmintest;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

public interface CollectorScheduler {

	List<Instant> getNextDates(Integer userId, String tableName);
	Boolean resetOldActive(Duration maxAge);

}
