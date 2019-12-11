package org.nemach.garmintest;

import java.io.IOException;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

import org.nemach.garmintest.json.DailyHeartRateJsonFactory;
import org.nemach.garmintest.pojo.DailyHeartRate;

public class GarminGetDailyHeartRate {

	protected GarminConnectClient gc;

	public GarminGetDailyHeartRate(GarminConnectClient gc) {
		this.gc = gc;
	}

	public DailyHeartRate doGet(Instant date, DailyHeartRate dhr) throws IOException {
		String dateString = date.atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		StringBuffer url = new StringBuffer("https://connect.garmin.com/modern/proxy/wellness-service/wellness/dailyHeartRate");
		url.append("?date=").append(dateString);
		String response = gc.callService(url.toString());
		return DailyHeartRateJsonFactory.decodeDailyHeartRate(response, dhr);
	}
	
}
