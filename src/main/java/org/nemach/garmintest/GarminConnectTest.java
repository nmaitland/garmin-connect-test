/**
 * 
 */
package org.nemach.garmintest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @author Neil Maitland
 *
 */
public class GarminConnectTest {

	private static Logger LOGGER = Logger.getLogger(GarminConnectTest.class.getName());

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		GarminConnectClient gc = null;
		
//		try {
//			Properties props = loadProperties();
//			gc = new GarminConnectClient(props.getProperty("username"), props.getProperty("password"));
//			gc.initialiseSession();
//		}catch (Exception e) {
//			e.printStackTrace();
//			System.exit(1);
//		}
	
		// https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate?date=2019-05-25
		// first data at 2017-06-22
		LocalDateTime startDate = LocalDateTime.of(2017, 06, 22, 22, 00);
		String dateString = startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")); 
//		String nextHeartrate = gc.callService("https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate?date=" + dateString);
		
		String nextHeartrate = "{\r\n" + 
				"	\"userProfilePK\": 46720859,\r\n" + 
				"	\"calendarDate\": \"2019-05-25\",\r\n" + 
				"	\"startTimestampGMT\": \"2019-05-24T22:00:00.0\",\r\n" + 
				"	\"endTimestampGMT\": \"2019-05-25T22:00:00.0\",\r\n" + 
				"	\"startTimestampLocal\": \"2019-05-25T00:00:00.0\",\r\n" + 
				"	\"endTimestampLocal\": \"2019-05-26T00:00:00.0\",\r\n" + 
				"	\"maxHeartRate\": 131,\r\n" + 
				"	\"minHeartRate\": 44,\r\n" + 
				"	\"restingHeartRate\": 51,\r\n" + 
				"	\"lastSevenDaysAvgRestingHeartRate\": 51,\r\n" + 
				"	\"heartRateValues\": [\r\n" + 
				"		[\r\n" + 
				"			1558735200000,\r\n" + 
				"			55\r\n" + 
				"		],\r\n" + 
				"		[\r\n" + 
				"			1558735320000,\r\n" + 
				"			55\r\n" + 
				"		]\r\n" + 
				"\r\n" + 
				"	],\r\n" + 
				"	\"heartRateValueDescriptors\": [\r\n" + 
				"		{\r\n" + 
				"			\"key\": \"timestamp\",\r\n" + 
				"			\"index\": 0\r\n" + 
				"		},\r\n" + 
				"		{\r\n" + 
				"			\"key\": \"heartrate\",\r\n" + 
				"			\"index\": 1\r\n" + 
				"		}\r\n" + 
				"	]\r\n" + 
				"}";
		LOGGER.fine(nextHeartrate);
		
		DailyHeartRate heartRate = null;
		try {
			heartRate = DailyHeartRate.mapper.readValue(nextHeartrate, DailyHeartRate.class);
		} catch (JsonProcessingException e) {
			LOGGER.severe(e.toString());
			System.exit(2);
		}
		heartRate.getHeartrateSamples().forEach( (k, v) -> 
			LOGGER.info(k.toString() + "=" + v.toString()));		
	}
	
	static Properties loadProperties() throws FileNotFoundException, IOException {
		String rootPath = Thread.currentThread().getContextClassLoader().getResource("").getPath();
		String appConfigPath = rootPath + "application.properties";
		 
		Properties appProps = new Properties();
		appProps.load(new FileInputStream(appConfigPath));

		return appProps;
	}
	
	void initialiseLogger() {
		Logger log = Logger.getLogger("my.logger");
		ConsoleHandler handler = new ConsoleHandler();
		handler.setFormatter(new SimpleFormatter());
		handler.setLevel(Level.ALL);
		log.addHandler(handler);
	}

}
