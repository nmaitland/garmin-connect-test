/**
 * 
 */
package org.nemach.garmintest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * @author Neil Maitland
 *
 */
public class GarminConnectTest {

	private static Logger LOGGER = Logger.getLogger(GarminConnectTest.class.getName());

    // Create an EntityManagerFactory when you start the application.
    private static EntityManagerFactory ENTITY_MANAGER_FACTORY;
	/**
	 * @param args
	 */
	public static void main(String[] args) {

		try {
			Properties props = loadProperties();
			initialisePersistence(props.getProperty("jdbc.user"), props.getProperty("jdbc.password"));
			GarminConnectClient gc = null;
//		
//			gc = new GarminConnectClient(props.getProperty("username"), props.getProperty("password"));
//			gc.initialiseSession();
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
	
		// https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate?date=2019-05-25
		// first data at 2017-06-22
//		LocalDateTime startDate = LocalDateTime.of(2017, 06, 22, 22, 00);
//		String dateString = startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")); 
//		String nextHeartrate = gc.callService("https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate?date=" + dateString);
		
//		DailyHeartRate heartRate = null;
//		try {
//			heartRate = DailyHeartRate.mapper.readValue(nextHeartrate, DailyHeartRate.class);
//		} catch (JsonProcessingException e) {
//			LOGGER.severe(e.toString());
//			System.exit(2);
//		}
	}

	private static void initialisePersistence(String user, String password) {
		Map<String, String> props = new HashMap<>();
        props.put("javax.persistence.jdbc.user", user);
        props.put("javax.persistence.jdbc.password", password);
		ENTITY_MANAGER_FACTORY = Persistence.createEntityManagerFactory("garmintest", props);		
	}
	
	private static Properties loadProperties() throws FileNotFoundException, IOException {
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
