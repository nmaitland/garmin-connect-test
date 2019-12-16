/**
 * 
 */
package org.nemach.garmintest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Properties;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import org.nemach.garmintest.pojo.DailyHeartRate;
import org.nemach.garmintest.pojo.UserInfo;

/**
 * @author Neil Maitland
 *
 */
public class GarminConnectGetTest {

	private static Logger LOGGER = Logger.getLogger(GarminConnectGetTest.class.getName());

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try {
			new GarminConnectGetTest();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public GarminConnectGetTest() throws Exception {
		initialiseLogger();
		Properties props = loadProperties();
		GarminConnectClient gc = null;

		// https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate?date=2019-05-25
		// first data at 2017-06-22
		gc = new GarminConnectClient(props.getProperty("email"), props.getProperty("password"));
		gc.initialiseSession();

		GarminGetUserInfo userInfoGetter = new GarminGetUserInfo(gc);
		UserInfo userInfo = userInfoGetter.doGet();
		LOGGER.info(userInfo.toString());

		Instant startDate = LocalDateTime.of(2019, 12, 14, 00, 00).toInstant(ZoneOffset.UTC);
		
		GarminGetDailyHeartRate dhrGetter = new GarminGetDailyHeartRate(gc);
		DailyHeartRate dhr = new DailyHeartRate();
		dhrGetter.doGet(startDate, dhr);
		LOGGER.info(dhr.toString());
//		String path = "//tmp//dailyheartrate3.json";
//		Files.write(Paths.get(path), nextHeartrate.getBytes());
		
		GarminGetActivitiesForDailySummary dsGetter = new GarminGetActivitiesForDailySummary(gc);
		String result = dsGetter.doGet(userInfo.getDisplayName(), startDate);
		LOGGER.info(result);
		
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
