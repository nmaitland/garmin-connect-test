//package org.nemach.garmintest;
//
//import java.time.LocalDateTime;
//import java.time.OffsetDateTime;
//import java.time.ZoneOffset;
//import java.time.format.DateTimeFormatter;
//import java.time.format.DateTimeParseException;
//
//import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBAttribute;
//import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBHashKey;
//import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTable;
//
//@DynamoDBTable(tableName="DailyHeartRate")
//public class DailyHeartRateDynamoDB extends DailyHeartRate {
//
//	/**
//	 * 
//	 */
//	private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss.S");
//
//	/**
//	 * @return the userProfilePK
//	 */
//	@DynamoDBHashKey(attributeName="UserProfilePK")
//	public Integer getUserProfilePK() {
//		return userProfilePK;
//	}
//
//	@DynamoDBHashKey(attributeName="StartTimeStamp")
//	public String getStartTimestampGMTString() {
//		return startTimestampGMT.toString();
//	}
//
//	@DynamoDBAttribute(attributeName="EndTimeStamp")
//	public String getEndTimestampGMTString() {
//		return endTimestampGMT.toString();
//	}
//
//	/**
//	 * @param endTimestampGMT the endTimestampGMT to set
//	 */
//	public void setEndTimestampGMT(String endTimestampGMT) {
//		try {
//			this.endTimestampGMT = LocalDateTime.parse(endTimestampGMT, dateFormatter).toInstant(ZoneOffset.UTC);
//		}  catch (DateTimeParseException e) {
//			endTimestampGMT = "2019-05-25T22:00:00Z";
//			this.endTimestampGMT = OffsetDateTime.parse(endTimestampGMT).toInstant();
//		}
//	}
//
////	/**
////	 * @return the maxHeartRate
////	 */
////	public Integer getMaxHeartRate() {
////		return maxHeartRate;
////	}
////
////	/**
////	 * @param maxHeartRate the maxHeartRate to set
////	 */
////	public void setMaxHeartRate(Integer maxHeartRate) {
////		this.maxHeartRate = maxHeartRate;
////	}
////
////	/**
////	 * @return the minHeartRate
////	 */
////	public Integer getMinHeartRate() {
////		return minHeartRate;
////	}
////
////	/**
////	 * @param minHeartRate the minHeartRate to set
////	 */
////	public void setMinHeartRate(Integer minHeartRate) {
////		this.minHeartRate = minHeartRate;
////	}
////
////	/**
////	 * @return the restingHeartRate
////	 */
////	public Integer getRestingHeartRate() {
////		return restingHeartRate;
////	}
////
////	/**
////	 * @param restingHeartRate the restingHeartRate to set
////	 */
////	public void setRestingHeartRate(Integer restingHeartRate) {
////		this.restingHeartRate = restingHeartRate;
////	}
////
////	/**
////	 * @return the lastSevenDaysAvgRestingHeartRate
////	 */
////	public Integer getLastSevenDaysAvgRestingHeartRate() {
////		return lastSevenDaysAvgRestingHeartRate;
////	}
////
////	/**
////	 * @param lastSevenDaysAvgRestingHeartRate the lastSevenDaysAvgRestingHeartRate
////	 *                                         to set
////	 */
////	public void setLastSevenDaysAvgRestingHeartRate(Integer lastSevenDaysAvgRestingHeartRate) {
////		this.lastSevenDaysAvgRestingHeartRate = lastSevenDaysAvgRestingHeartRate;
////	}
////
//
//}