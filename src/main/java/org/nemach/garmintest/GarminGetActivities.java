package org.nemach.garmintest;

public class GarminGetActivities {

	protected GarminConnectClient gc;
	protected Integer batchSize = 20;

	public GarminGetActivities(GarminConnectClient gc) {
		this.gc = gc;
	}

	public String doGet(Integer startingIndex) {
		// https://connect.garmin.com/modern/proxy/activitylist-service/activities/search/activities?limit=20&start=0
		StringBuffer url = new StringBuffer("https://connect.garmin.com/modern/proxy/activitylist-service/activities/search/activities");
		url.append("?limit=").append(batchSize).append("&start=").append(startingIndex);
		String response = gc.callService(url.toString());
		return response;
	}
	
}
