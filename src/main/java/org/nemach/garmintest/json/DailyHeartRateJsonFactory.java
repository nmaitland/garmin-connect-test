package org.nemach.garmintest.json;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

import org.nemach.garmintest.pojo.DailyHeartRate;
import org.nemach.garmintest.pojo.HeartRateDescriptor;
import org.nemach.garmintest.pojo.HeartRateSample;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.InjectableValues;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @author neil
 * Need to convert the string timestamps to Instants, and they require a dedicated formatter.
 * Also construct a proper structure for the HR samples
 * There's probably a better way of doing this still without messing with the POJO.
 *
 */
public class DailyHeartRateJsonFactory {

	private static Logger LOGGER = Logger.getLogger(DailyHeartRateJsonFactory.class.getName());
	private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss.S");

	@JsonCreator
	private DailyHeartRateJsonFactory(
			@JacksonInject("existingDHR") DailyHeartRate dhr,
			@JsonProperty("userProfilePK") Integer userProfilePK,
			@JsonProperty("startTimestampGMT") String startTimestampGMT,
			@JsonProperty("endTimestampGMT") String endTimestampGMT,
			@JsonProperty("startTimestampLocal") String startTimestampLocal,
			@JsonProperty("endTimestampLocal") String endTimestampLocal,
			@JsonProperty("maxHeartRate") Integer maxHeartRate, 
			@JsonProperty("minHeartRate") Integer minHeartRate,
			@JsonProperty("restingHeartRate") Integer restingHeartRate,
			@JsonProperty("lastSevenDaysAvgRestingHeartRate") Integer lastSevenDaysAvgRestingHeartRate,
			@JsonProperty("calendarDate") String calendarDate,
			@JsonProperty("heartRateValues") List<List<Long>> heartRateValues,
			@JsonProperty("heartRateValueDescriptors") List<HeartRateDescriptor> heartRateValueDescriptors) {
		dhr.setProfileId(userProfilePK);
		dhr.setStartTimestampGMT(LocalDateTime.parse(startTimestampGMT, dateFormatter).toInstant(ZoneOffset.UTC));
		dhr.setEndTimestampGMT(LocalDateTime.parse(endTimestampGMT, dateFormatter).toInstant(ZoneOffset.UTC));
		dhr.setStartTimestampLocal(LocalDateTime.parse(startTimestampLocal, dateFormatter).toInstant(ZoneOffset.UTC));
		dhr.setEndTimestampLocal(LocalDateTime.parse(endTimestampLocal, dateFormatter).toInstant(ZoneOffset.UTC));
		dhr.setMaxHeartRate(maxHeartRate);
		dhr.setMinHeartRate(minHeartRate);
		dhr.setRestingHeartRate(restingHeartRate);
		dhr.setLastSevenDaysAvgRestingHeartRate(lastSevenDaysAvgRestingHeartRate);
		dhr.setCalendarDate(calendarDate);
		List<HeartRateSample> heartrateSamples = 
				createHeartrateSamples(heartRateValues, heartRateValueDescriptors);
		dhr.setHeartrateSamples(heartrateSamples);
	}

	/**
	 * @param decode Descriptors
	 */
	private Integer getIndexFromDescriptor(List<HeartRateDescriptor> heartRateValueDescriptors, String key) {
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

	/**
	 * @param create HeartrateSamples
	 */
	private List<HeartRateSample> createHeartrateSamples( 
			List<List<Long>> heartRateValues,
			List<HeartRateDescriptor> heartRateValueDescriptors) {
		final List<HeartRateSample> heartrateSamples = new ArrayList<>();
		if (null != heartRateValues) {
			if (null != heartRateValueDescriptors) {
				Integer dateDescriptorIndex = getIndexFromDescriptor(heartRateValueDescriptors, "timestamp");
				Integer hrDescriptorIndex = getIndexFromDescriptor(heartRateValueDescriptors, "heartrate");
				if (null != dateDescriptorIndex && null != hrDescriptorIndex) {
					heartRateValues.forEach(sample -> {
						LOGGER.finer(sample.toString());
						if (null != sample.get(hrDescriptorIndex) && null != sample.get(dateDescriptorIndex)) {
							Instant date = Instant.from(Instant.ofEpochSecond(sample.get(dateDescriptorIndex) / 1000));
							heartrateSamples.add(new HeartRateSample(date, sample.get(hrDescriptorIndex).intValue()));
						}
					});
				} else {
					LOGGER.warning("HeartRate json decode failed - descriptor indexes not found");
				}

			} else {
				LOGGER.warning("HeartRate json decode failed - no HR descriptors");
			}
		}
		return heartrateSamples;
	}

	/**
	 * 
	 */
	public static DailyHeartRate decodeDailyHeartRate(String json) throws IOException {
		DailyHeartRate hr = new DailyHeartRate();
		decodeDailyHeartRate(json, hr);
		return hr;
	}
	
	/**
	 * 
	 */
	public static DailyHeartRate decodeDailyHeartRate(String json, DailyHeartRate hr) throws IOException {
		ObjectMapper om = new Java8ObjectMapper();
		InjectableValues.Std injectableValues = new InjectableValues.Std();
		injectableValues.addValue("existingDHR", hr);
		om.setInjectableValues(injectableValues);
		om.readValue(json, DailyHeartRateJsonFactory.class);
		return hr;
	}

}