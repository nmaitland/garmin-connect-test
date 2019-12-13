/**
 * 
 */
package org.nemach.garmintest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.Properties;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import org.nemach.garmintest.dynamodb.CollectorJobStatusDynamoDB;
import org.nemach.garmintest.dynamodb.CollectorSchedulerDynamoDB;
import org.nemach.garmintest.dynamodb.DailyHeartRateDynamoDB;
import org.nemach.garmintest.dynamodb.DynamoDBCreatorCollectorJobStatus;
import org.nemach.garmintest.dynamodb.DynamoDBCreatorDailyHeartRate;
import org.nemach.garmintest.pojo.CollectorJobStatus.CollectionStatus;
import org.nemach.garmintest.pojo.UserInfo;

import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;


/**
 * @author Neil Maitland
 *
 */
public class GarminConnect {

	@SuppressWarnings("unused")
	private static Logger LOGGER = Logger.getLogger(GarminConnect.class.getName());

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try {
			new GarminConnect();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public GarminConnect() throws Exception {
		initialiseLogger();
		Properties props = loadProperties();
		GarminConnectClient gc = null;

		String email = props.getProperty("email");
		gc = new GarminConnectClient(email, props.getProperty("password"));
		gc.initialiseSession();

		GarminGetUserInfo userInfoGetter = new GarminGetUserInfo(gc);
		UserInfo userInfo = userInfoGetter.doGet();

		AmazonDynamoDB client = AmazonDynamoDBClientBuilder.standard()
				.build();
		DBManager jobCreator = new DynamoDBCreatorCollectorJobStatus(client);
		DBManager dhrCreator = new DynamoDBCreatorDailyHeartRate(client);
		
//		jobCreator.drop();
//		dhrCreator.drop();
		if (!jobCreator.exists()) {
			jobCreator.create();
		}
		if (!dhrCreator.exists()) {
			dhrCreator.create();
		}
		
		DynamoDBMapper mapper = new DynamoDBMapper(client);
		CollectorScheduler schedule = new CollectorSchedulerDynamoDB(client);
		schedule.createTable(userInfo.getProfileId(), "DailyHeartRate", Instant.parse("2017-10-01T15:00:00.00Z"));
		
		Boolean done = false;
		GarminGetDailyHeartRate dhrGetter = new GarminGetDailyHeartRate(gc);
		while (!done) {
			List<CollectorJobStatusDynamoDB> moreJobs = schedule.getNextDates(userInfo.getProfileId(), "DailyHeartRate");
			if (moreJobs.isEmpty()) {
				done = true;
			}
			else {
				Instant now = Instant.now();
				for (CollectorJobStatusDynamoDB job: moreJobs) {
					DailyHeartRateDynamoDB dhr = new DailyHeartRateDynamoDB();
					dhrGetter.doGet(job.getDate(), dhr);
					mapper.save(dhr);
					job.setLastChange(now);
					job.setStatus(CollectionStatus.COLLECTED);
					mapper.save(job);
				}
			}
		}
	}

	private Properties loadProperties() throws FileNotFoundException, IOException {
		String rootPath = Thread.currentThread().getContextClassLoader().getResource("").getPath();
		String appConfigPath = rootPath + "application.properties";
		Properties appProps = new Properties();
		appProps.load(new FileInputStream(appConfigPath));
		return appProps;
	}

	private void initialiseLogger() {
		Logger log = Logger.getLogger("my.logger");
		ConsoleHandler handler = new ConsoleHandler();
		handler.setFormatter(new SimpleFormatter());
		handler.setLevel(Level.ALL);
		log.addHandler(handler);
	}

}
