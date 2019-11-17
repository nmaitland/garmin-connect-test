package org.nemach.garmintest;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBAttribute;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBHashKey;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBIgnore;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBTable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@DynamoDBTable(tableName="DailyHeartRate")
public class DailyHeartRate implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 882584893854362260L;
	public static ObjectMapper mapper = new Java8ObjectMapper();
	private static Logger LOGGER = Logger.getLogger(DailyHeartRate.class.getName());
	private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss.S");

	private Integer userProfilePK;
	private Instant startTimestampGMT;
	private Instant endTimestampGMT;
	private Integer maxHeartRate;
	private Integer minHeartRate;
	private Integer restingHeartRate;
	private Integer lastSevenDaysAvgRestingHeartRate;
	private List<List<Long>> heartRateValues;
	private List<HeartRateDescriptor> heartRateValueDescriptors;

//	ignore these - can be derived
//	private Instant calendarDate;
//	private Instant startTimestampLocal;
//	private Instant endTimestampLocal;

	/**
	 * @return the userProfilePK
	 */
	@Id
	@DynamoDBHashKey(attributeName="UserProfilePK")
	public Integer getUserProfilePK() {
		return userProfilePK;
	}

	/**
	 * @param userProfilePK the userProfilePK to setDailyHeartRate
	 */
	public void setUserProfilePK(Integer userProfilePK) {
		this.userProfilePK = userProfilePK;
	}

	/**
	 * @return the startTimestampGMT
	 */
	@Id
	@DynamoDBIgnore
	public Instant getStartTimestampGMT() {
		return startTimestampGMT;
	}

	@DynamoDBHashKey(attributeName="StartTimeStamp")
	public String getStartTimestampGMTString() {
		return startTimestampGMT.toString();
	}

	/**
	 * @param startTimestampGMT the startTimestampGMT to set
	 */
	public void setStartTimestampGMT(String startTimestampGMT) {
		this.startTimestampGMT = LocalDateTime.parse(startTimestampGMT, dateFormatter).toInstant(ZoneOffset.UTC);
	}

	/**
	 * @return the endTimestampGMT
	 */
	@DynamoDBIgnore
	public Instant getEndTimestampGMT() {
		return endTimestampGMT;
	}

	@DynamoDBAttribute(attributeName="EndTimeStamp")
	public String getEndTimestampGMTString() {
		return endTimestampGMT.toString();
	}

	/**
	 * @param endTimestampGMT the endTimestampGMT to set
	 */
	public void setEndTimestampGMT(String endTimestampGMT) {
		try {
			this.endTimestampGMT = LocalDateTime.parse(endTimestampGMT, dateFormatter).toInstant(ZoneOffset.UTC);
		}  catch (DateTimeParseException e) {
			endTimestampGMT = "2019-05-25T22:00:00Z";
			this.endTimestampGMT = OffsetDateTime.parse(endTimestampGMT).toInstant();
		}
	}

	/**
	 * @return the maxHeartRate
	 */
	public Integer getMaxHeartRate() {
		return maxHeartRate;
	}

	/**
	 * @param maxHeartRate the maxHeartRate to set
	 */
	public void setMaxHeartRate(Integer maxHeartRate) {
		this.maxHeartRate = maxHeartRate;
	}

	/**
	 * @return the minHeartRate
	 */
	public Integer getMinHeartRate() {
		return minHeartRate;
	}

	/**
	 * @param minHeartRate the minHeartRate to set
	 */
	public void setMinHeartRate(Integer minHeartRate) {
		this.minHeartRate = minHeartRate;
	}

	/**
	 * @return the restingHeartRate
	 */
	public Integer getRestingHeartRate() {
		return restingHeartRate;
	}

	/**
	 * @param restingHeartRate the restingHeartRate to set
	 */
	public void setRestingHeartRate(Integer restingHeartRate) {
		this.restingHeartRate = restingHeartRate;
	}

	/**
	 * @return the lastSevenDaysAvgRestingHeartRate
	 */
	public Integer getLastSevenDaysAvgRestingHeartRate() {
		return lastSevenDaysAvgRestingHeartRate;
	}

	/**
	 * @param lastSevenDaysAvgRestingHeartRate the lastSevenDaysAvgRestingHeartRate
	 *                                         to set
	 */
	public void setLastSevenDaysAvgRestingHeartRate(Integer lastSevenDaysAvgRestingHeartRate) {
		this.lastSevenDaysAvgRestingHeartRate = lastSevenDaysAvgRestingHeartRate;
	}

	/**
	 * @return the heartRateValues
	 */
	@Transient
	@DynamoDBIgnore
	public List<List<Long>> getHeartRateValues() {
		return heartRateValues;
	}

	/**
	 * @param heartRateValues the heartRateValues to set
	 */
	public void setHeartRateValues(List<List<Long>> heartRateValues) {
		this.heartRateValues = heartRateValues;
	}

	/**
	 * @return the heartRateValueDescriptors
	 */
	@Transient
	@DynamoDBIgnore
	public List<HeartRateDescriptor> getHeartRateValueDescriptors() {
		return heartRateValueDescriptors;
	}

	/**
	 * @param heartRateValueDescriptors the heartRateValueDescriptors to set
	 */
	public void setHeartRateValueDescriptors(List<HeartRateDescriptor> heartRateValueDescriptors) {
		this.heartRateValueDescriptors = heartRateValueDescriptors;
	}

	@Transient
	@DynamoDBIgnore
	private Integer getIndexFromDescriptor(String key) {
		Integer index = null;
		if (null != heartRateValueDescriptors) {
			Iterator<HeartRateDescriptor> it = heartRateValueDescriptors.iterator();
			do {
				HeartRateDescriptor des = it.next();
				if (key.equals(des.getKey())) {
					index = des.getIndex();
				}
			} while (it.hasNext() && index == null);
		}
		return index;
	}

	@Transient
	@DynamoDBIgnore
	public Map<Instant, Integer> getHeartrateSamples() {
		TreeMap<Instant, Integer> heartrateSamples = new TreeMap<>();
		Integer dateIndex = getIndexFromDescriptor("timestamp");
		Integer hrIndex = getIndexFromDescriptor("heartrate");
		if (null != heartRateValues && null != dateIndex && null != hrIndex) {
			heartRateValues.forEach(sample -> {
				LOGGER.finer(sample.toString());
				if (null != sample.get(hrIndex) && null != sample.get(dateIndex)) {
					Instant date = Instant.from(Instant.ofEpochSecond(sample.get(dateIndex) / 1000));
					heartrateSamples.put(date, sample.get(hrIndex).intValue());
				}
			});
		}
		return heartrateSamples;
	}

}