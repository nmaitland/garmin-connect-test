/**
 * 
 */
package org.nemach.garmintest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.hibernate.Session;
import org.nemach.garmintest.jpa.DailyHeartRateJpa;
import org.nemach.garmintest.json.DailyHeartRateJsonFactory;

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

		gc = new GarminConnectClient(props.getProperty("username"), props.getProperty("password"));
		gc.initialiseSession();
		
		LocalDateTime startDate = LocalDateTime.of(2019, 10, 26, 00, 00);
		String dateString = startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		String nextHeartrate = gc.callService(
				"https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate?date=" + dateString);

		DailyHeartRateJpa heartRate = new DailyHeartRateJpa(
				DailyHeartRateJsonFactory.decodeDailyHeartRate(nextHeartrate));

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
