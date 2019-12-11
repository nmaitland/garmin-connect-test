package org.nemach.garmintest.jpa;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.hibernate.Session;
import org.nemach.garmintest.json.DailyHeartRateJsonFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test(enabled=false)
class HeartRateJpaTest {

	private String heartRateExample;

	public HeartRateJpaTest() throws IOException, URISyntaxException {
		URL path = getClass().getClassLoader().getResource("dailyheartrate3.json");
		heartRateExample = new String(Files.readAllBytes(Paths.get(path.toURI())));
	}

	public void testJpaLoad() throws IOException {

		initialiseLogger();
		Properties props = loadProperties();
		EntityManagerFactory emf = initialisePersistence(props.getProperty("jdbc.user"),
				props.getProperty("jdbc.password"));
		EntityManager em = emf.createEntityManager();
		DailyHeartRateJpa heartRate = new DailyHeartRateJpa(
				DailyHeartRateJsonFactory.decodeDailyHeartRate(heartRateExample));

		Session session = em.unwrap(Session.class);
		session.beginTransaction();
		session.persist(heartRate);
		session.flush();
		session.getTransaction().commit();
		
		em.clear();
		
		Query q = em.createQuery("select dhr from DailyHeartRateJpa dhr where dhr.profileId = :userid AND dhr.calendarDate = :calenderdate");
		q.setParameter("userid", heartRate.getProfileId());
		q.setParameter("calenderdate", heartRate.getCalendarDate());
		@SuppressWarnings("unchecked")
		List<DailyHeartRateJpa> heartRates = q.getResultList();
		Assert.assertEquals(heartRates.size(), 1);
		Assert.assertEquals(heartRates.get(0).getStartTimestampGMT(), heartRate.getStartTimestampGMT());
		Assert.assertEquals(heartRates.get(0).getHeartrateSamplesJpa().size(), heartRate.getHeartrateSamplesJpa().size());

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