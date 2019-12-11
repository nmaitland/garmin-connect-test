package org.nemach.garmintest;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.nemach.garmintest.json.UserInfoJsonFactory;
import org.nemach.garmintest.pojo.UserInfo;

//{
//    "runningTrainingSpeed": 0,
//    "swimmingTrainingSpeed": 0,
//    "showRecentDevice": true,
//    "twitterUrl": null,
//    "levelIsViewed": true,
//    "bio": null,
//    "activityStartVisibility": "public",
//    "cyclingTrainingSpeed": 0,
//    "showHeight": false,
//    "showBadges": true,
//    "levelUpdateDate": "2018-07-14T10:24:50.0",
//    "id": 351256710,
//    "showRecentFavorites": true,
//    "makeGolfScorecardsPrivate": false,
//    "activityHeartRateVisibility": "public",
//    "profileVisibility": "public",
//    "nameApproved": true,
//    "garminGUID": "02a1136b-85f0-4442-86dc-5c371b8f9808",
//    "otherMotivation": null,
//    "showAgeRange": false,
//    "showLifetimeTotals": true,
//    "favoriteCyclingActivityTypes": [
//        "road",
//        "mountain"
//    ],
//    "cyclingClassification": "recreation",
//    "otherPrimaryActivity": null,
//    "userRoles": [
//        "ROLE_CONNECTUSER",
//        "ROLE_FITNESS_USER",
//        "ROLE_WELLNESS_USER",
//        "ROLE_CONNECT_2_USER"
//    ],
//    "profileId": 46720859,
//    "showActivityClass": false,
//    "profileImageUrlSmall": "https://s3.amazonaws.com/garmin-connect-prod/profile_images/e8abbccb-e7ac-4379-89be-5617f5aeb456-46720859.png",
//    "showRecentGear": false,
//    "showLast12Months": true,
//    "showGender": false,
//    "displayName": "nemach",
//    "personalWebsite": null,
//    "motivation": 2,
//    "primaryActivity": "cycling",
//    "facebookUrl": null,
//    "userLevel": 3,
//    "userPro": false,
//    "favoriteActivityTypes": [
//        "cycling",
//        "snow_sports"
//    ],
//    "courseVisibility": "public",
//    "userPoint": 87,
//    "badgeVisibility": "following",
//    "fullName": "Neil Maitland",
//    "showWeightClass": true,
//    "allowGolfScoringByConnections": true,
//    "levelPointThreshold": 140,
//    "userName": "neil@hydeabbey.net",
//    "showVO2Max": false,
//    "allowGolfLiveScoring": false,
//    "profileImageUrlMedium": "https://s3.amazonaws.com/garmin-connect-prod/profile_images/ef03a9d5-e3f0-42f0-93dc-6690bc8afc33-46720859.png",
//    "otherActivity": null,
//    "showUpcomingEvents": true,
//    "showAge": false,
//    "profileImageUrlLarge": "https://s3.amazonaws.com/garmin-connect-prod/profile_images/52d1dda6-675f-40f5-b1df-bad4babed7da-46720859.png",
//    "location": "Hettlingen",
//    "showPersonalRecords": true,
//    "activityMapVisibility": "public",
//    "userProfileFullName": "Neil Maitland",
//    "cyclingMaxAvgPower": 0,
//    "showWeight": false,
//    "activityPowerVisibility": "public"
//}

public class GarminGetUserInfo {

	protected GarminConnectClient gc;

	public GarminGetUserInfo(GarminConnectClient gc) {
		this.gc = gc;
	}

	public UserInfo doGet() throws IOException {

		StringBuffer url = new StringBuffer("https://connect.garmin.com/modern");
		String response = gc.callService(url.toString());

		final String regex = "window\\.VIEWER_SOCIAL_PROFILE = JSON\\.parse\\(\"(.*)\"\\);";
		final Pattern pattern = Pattern.compile(regex, Pattern.MULTILINE);
		final Matcher matcher = pattern.matcher(response);

		String socialProfile;
		if (matcher.find()) {
			socialProfile = matcher.group(1);
		} else {
			throw new GarminConnectException("Cannot find social profile in connection string");
		}
		socialProfile = socialProfile.replace("\\\"", "\"");

		UserInfo info = UserInfoJsonFactory.decode(socialProfile);
		return info;
	}

}
