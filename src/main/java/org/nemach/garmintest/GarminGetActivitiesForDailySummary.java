package org.nemach.garmintest;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class GarminGetActivitiesForDailySummary {

//	[
//	    {
//	        "activityId": 4335356892,
//	        "activityName": "Zwift - Watopia",
//	        "description": null,
//	        "startTimeLocal": "2019-12-14T07:44:05.0",
//	        "startTimeGMT": "2019-12-14T06:44:05.0",
//	        "activityType": {
//	            "typeId": 152,
//	            "typeKey": "virtual_ride",
//	            "parentTypeId": 2,
//	            "sortOrder": 80
//	        },
//	        "eventType": {
//	            "typeId": 9,
//	            "typeKey": "uncategorized",
//	            "sortOrder": 10
//	        },
//	        "distance": 2052.25,
//	        "duration": 438,
//	        "ownerId": 46720859,
//	        "ownerDisplayName": "nemach",
//	        "calories": 53,
//	        "bmrCalories": 9.287222222222223,
//	        "activeCalories": 43.712777777777774,
//	        "steps": null,
//	        "privacy": {
//	            "typeId": 3,
//	            "typeKey": "subscribers"
//	        },
//	        "requestorHasAccess": true,
//	        "elapsedDuration": 438,
//	        "maxDepth": null,
//	        "diveNumber": null,
//	        "bottomTime": null,
//	        "minTemperature": null,
//	        "lapCount": 1,
//	        "workoutId": null,
//	        "strokes": 0,
//	        "avgRespirationRate": null,
//	        "averageHR": 132,
//	        "activeSets": null,
//	        "favorite": false,
//	        "pr": false,
//	        "parent": false,
//	        "atpActivity": false,
//	        "purposefull": false
//	    },
//	    {
//	        "activityId": 4335643082,
//	        "activityName": "Zwift - SZR  Endurance Ride (C)",
//	        "description": null,
//	        "startTimeLocal": "2019-12-14T07:55:28.0",
//	        "startTimeGMT": "2019-12-14T06:55:28.0",
//	        "activityType": {
//	            "typeId": 152,
//	            "typeKey": "virtual_ride",
//	            "parentTypeId": 2,
//	            "sortOrder": 80
//	        },
//	        "eventType": {
//	            "typeId": 9,
//	            "typeKey": "uncategorized",
//	            "sortOrder": 10
//	        },
//	        "distance": 104631.0703125,
//	        "duration": 9700.517578125,
//	        "ownerId": 46720859,
//	        "ownerDisplayName": "nemach",
//	        "calories": 1617,
//	        "bmrCalories": 205.68690049913195,
//	        "activeCalories": 1411.313099500868,
//	        "steps": null,
//	        "privacy": {
//	            "typeId": 3,
//	            "typeKey": "subscribers"
//	        },
//	        "requestorHasAccess": true,
//	        "elapsedDuration": 9700.517578125,
//	        "maxDepth": null,
//	        "diveNumber": null,
//	        "bottomTime": null,
//	        "minTemperature": null,
//	        "lapCount": 1,
//	        "workoutId": null,
//	        "strokes": 0,
//	        "avgRespirationRate": null,
//	        "averageHR": 145,
//	        "activeSets": null,
//	        "favorite": false,
//	        "pr": false,
//	        "parent": false,
//	        "atpActivity": false,
//	        "purposefull": false
//	    }
//	]
	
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
