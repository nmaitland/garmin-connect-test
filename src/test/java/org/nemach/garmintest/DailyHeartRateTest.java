package org.nemach.garmintest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

@Test
class DailyHeartRateTest {
	
	private String heartRateExample;
	
	public DailyHeartRateTest() throws IOException {
		String path = getClass().getClassLoader().getResource("dailyheartrate1.json").getPath();
		heartRateExample = new String(Files.readAllBytes(Paths.get(path)));
	}
	
	public void testJsonDecode() throws JsonMappingException, JsonProcessingException {
		DailyHeartRate heartRate = DailyHeartRate.mapper.readValue(heartRateExample, DailyHeartRate.class);

		Assert.assertEquals(LocalDateTime.parse("2019-05-24T22:00:00.000").toInstant(ZoneOffset.UTC), heartRate.getStartTimestampGMT());
		Assert.assertEquals(LocalDateTime.parse("2019-05-25T22:00:00.000").toInstant(ZoneOffset.UTC), heartRate.getEndTimestampGMT());
		Assert.assertEquals(44, heartRate.getMinHeartRate().intValue());
		Assert.assertEquals(131, heartRate.getMaxHeartRate().intValue());
		
		
		heartRate.getHeartrateSamples().forEach( (k, v) -> 
			Reporter.log(k.toString() + "=" + v.toString()));
		
		Map<Instant, Integer> expected = new TreeMap<> ();
		expected.put(LocalDateTime.parse("2019-05-24T22:00:00.000").toInstant(ZoneOffset.UTC), 55);
		expected.put(LocalDateTime.parse("2019-05-24T22:02:00.000").toInstant(ZoneOffset.UTC), 56);
		Iterator<Entry<Instant, Integer>> exp = expected.entrySet().iterator();
		
		heartRate.getHeartrateSamples().forEach( (k, v) -> {
					Entry<Instant, Integer> next = exp.next();
				Assert.assertEquals(k, next.getKey());
				Assert.assertEquals(v, next.getValue());
			}
		);

	}
}