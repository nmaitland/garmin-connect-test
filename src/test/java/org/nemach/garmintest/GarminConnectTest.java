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
public class GarminConnectTest {

	@SuppressWarnings("unused")
	private static Logger LOGGER = Logger.getLogger(GarminConnectTest.class.getName());

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try {
			new GarminConnectTest();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public GarminConnectTest() throws Exception {
		initialiseLogger();
		Properties props = loadProperties();
		EntityManagerFactory emf = initialisePersistence(props.getProperty("jdbc.user"),
				props.getProperty("jdbc.password"));
		EntityManager em = emf.createEntityManager();
		GarminConnectClient gc = null;

		// https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate?date=2019-05-25
		// first data at 2017-06-22
		gc = new GarminConnectClient(props.getProperty("username"), props.getProperty("password"));
		gc.initialiseSession();
		LocalDateTime startDate = LocalDateTime.of(2019, 10, 26, 00, 00);
		String dateString = startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		String nextHeartrate = gc.callService(
				"https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate?date=" + dateString);

//		String path = "//tmp//dailyheartrate3.json";
//		Files.write(Paths.get(path), nextHeartrate.getBytes());

		DailyHeartRateJpa heartRate = new DailyHeartRateJpa(
				DailyHeartRateJsonFactory.decodeDailyHeartRate(nextHeartrate));

		Session session = em.unwrap(Session.class);
		session.beginTransaction();
		session.saveOrUpdate(heartRate);
		session.flush();
		session.getTransaction().commit();
		em.close();
		emf.close();
	}

	private EntityManagerFactory initialisePersistence(String user, String password) {
		Map<String, String> props = new HashMap<>();
		props.put("javax.persistence.jdbc.user", user);
		props.put("javax.persistence.jdbc.password", password);
		return Persistence.createEntityManagerFactory("garmintest", props);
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
