package org.nemach.garmintest;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class GarminGetActivitiesForDailySummary {

//	{
//	    "activityId": 4192583693,
//	    "activityName": "Hettlingen Road Cycling",
//	    "description": null,
//	    "startTimeLocal": "2019-10-26T08:52:40.0",
//	    "startTimeGMT": "2019-10-26T06:52:40.0",
//	    "activityType": {
//	        "typeId": 10,
//	        "typeKey": "road_biking",
//	        "parentTypeId": 2,
//	        "sortOrder": 14
//	    },
//	    "eventType": {
//	        "typeId": 9,
//	        "typeKey": "uncategorized",
//	        "sortOrder": 10
//	    },
//	    "distance": 79877.5390625,
//	    "duration": 10710.36328125,
//	    "ownerId": 46720859,
//	    "ownerDisplayName": "nemach",
//	    "calories": 1798,
//	    "bmrCalories": 226.60351942274303,
//	    "activeCalories": 1571.396480577257,
//	    "steps": null,
//	    "privacy": {
//	        "typeId": 3,
//	        "typeKey": "subscribers"
//	    },
//	    "requestorHasAccess": true,
//	    "elapsedDuration": 10710.36328125,
//	    "maxDepth": null,
//	    "diveNumber": null,
//	    "bottomTime": null,
//	    "minTemperature": 4,
//	    "lapCount": 1,
//	    "workoutId": null,
//	    "strokes": 15480,
//	    "avgRespirationRate": null,
//	    "averageHR": 146,
//	    "activeSets": null,
//	    "favorite": false,
//	    "pr": false,
//	    "parent": false,
//	    "atpActivity": false,
//	    "purposefull": false
//	}	
	
	protected GarminConnectClient gc;
	protected Integer batchSize = 20;

	public GarminGetActivitiesForDailySummary(GarminConnectClient gc) {
		this.gc = gc;
	}

	public String doGet(String userName, Instant date) {
		String dateString = date.atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		StringBuffer url = new StringBuffer("https://connect.garmin.com/modern/proxy/activitylist-service/activities/fordailysummary/");
		url.append(userName);
		url.append("?calendarDate=").append(dateString);
		String response = gc.callService(url.toString());
		return response;
	}
	
}
