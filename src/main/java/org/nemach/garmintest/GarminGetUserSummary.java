package org.nemach.garmintest;

import java.io.IOException;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

import org.nemach.garmintest.json.DailyHeartRateJsonFactory;
import org.nemach.garmintest.pojo.DailyHeartRate;

public class GarminGetUserSummary {

	protected GarminConnectClient gc;

	public GarminGetUserSummary(GarminConnectClient gc) {
		this.gc = gc;
	}

	public String doGet(String userName, Instant date) throws IOException {
		String dateString = date.atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		StringBuffer url = new StringBuffer("https://connect.garmin.com/modern/proxy/usersummary-service/usersummary/daily/");
		url.append(userName);
		url.append("?calendarDate=").append(dateString);
		String response = gc.callService(url.toString());
		return response;
	}
	
}
