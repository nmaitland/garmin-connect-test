package org.nemach.garmintest.json;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.nemach.garmintest.pojo.DailyHeartRate;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

@Test
class DailyHeartRateTest {
	
	private String heartRateExample;
	
	public DailyHeartRateTest() throws IOException, URISyntaxException {
		URL path = getClass().getClassLoader().getResource("dailyheartrate1.json");
		heartRateExample = new String(Files.readAllBytes(Paths.get(path.toURI())));
	}
	
	public void testJsonDecode() throws IOException {
		DailyHeartRate heartRate = DailyHeartRateJsonFactory.decodeDailyHeartRate(heartRateExample);

		Assert.assertEquals(LocalDateTime.parse("2019-05-24T22:00:00.000").toInstant(ZoneOffset.UTC), heartRate.getStartTimestampGMT());
		Assert.assertEquals(LocalDateTime.parse("2019-05-25T22:00:00.000").toInstant(ZoneOffset.UTC), heartRate.getEndTimestampGMT());
		Assert.assertEquals(44, heartRate.getMinHeartRate().intValue());
		Assert.assertEquals(131, heartRate.getMaxHeartRate().intValue());
		
		
		heartRate.getHeartrateSamples().forEach( s -> 
			Reporter.log(s.getTime().toString() + "=" + s.getHr().toString()));
		
		Map<Instant, Integer> expected = new TreeMap<> ();
		expected.put(LocalDateTime.parse("2019-05-24T22:00:00.000").toInstant(ZoneOffset.UTC), 55);
		expected.put(LocalDateTime.parse("2019-05-24T22:02:00.000").toInstant(ZoneOffset.UTC), 56);
		Iterator<Entry<Instant, Integer>> exp = expected.entrySet().iterator();
		
		heartRate.getHeartrateSamples().forEach( s -> {
					Entry<Instant, Integer> next = exp.next();
				Assert.assertEquals(s.getTime(), next.getKey());
				Assert.assertEquals(s.getHr(), next.getValue());
			}
		);
	}
	
	public void testJsonDecodeExistingObject() throws IOException {
		DailyHeartRate heartRate = new DailyHeartRate();
		DailyHeartRateJsonFactory.decodeDailyHeartRate(heartRateExample, heartRate);

		Assert.assertEquals(LocalDateTime.parse("2019-05-24T22:00:00.000").toInstant(ZoneOffset.UTC), heartRate.getStartTimestampGMT());
		Assert.assertEquals(LocalDateTime.parse("2019-05-25T22:00:00.000").toInstant(ZoneOffset.UTC), heartRate.getEndTimestampGMT());
		Assert.assertEquals(44, heartRate.getMinHeartRate().intValue());
		Assert.assertEquals(131, heartRate.getMaxHeartRate().intValue());
		
		
		heartRate.getHeartrateSamples().forEach( s -> 
			Reporter.log(s.getTime().toString() + "=" + s.getHr().toString()));
		
		Map<Instant, Integer> expected = new TreeMap<> ();
		expected.put(LocalDateTime.parse("2019-05-24T22:00:00.000").toInstant(ZoneOffset.UTC), 55);
		expected.put(LocalDateTime.parse("2019-05-24T22:02:00.000").toInstant(ZoneOffset.UTC), 56);
		Iterator<Entry<Instant, Integer>> exp = expected.entrySet().iterator();
		
		heartRate.getHeartrateSamples().forEach( s -> {
					Entry<Instant, Integer> next = exp.next();
				Assert.assertEquals(s.getTime(), next.getKey());
				Assert.assertEquals(s.getHr(), next.getValue());
			}
		);
	}
	
}