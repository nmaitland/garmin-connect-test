package org.nemach.garmintest.pojo;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

public class DailyHeartRate {

	/**
	 * 
	 */
	private Integer profileId;
	private Instant startTimestampGMT;
	private Instant endTimestampGMT;
	private Instant startTimestampLocal;
	private Instant endTimestampLocal;
	private Integer maxHeartRate;
	private Integer minHeartRate;
	private Integer restingHeartRate;
	private Integer lastSevenDaysAvgRestingHeartRate;
	private String calendarDate;
	private List<HeartRateSample> heartRateSamples;

	public DailyHeartRate(DailyHeartRate hr) {
		super();
		this.profileId = hr.getProfileId();
		this.startTimestampGMT = hr.getStartTimestampGMT();
		this.endTimestampGMT = hr.getEndTimestampGMT();
		this.startTimestampLocal = hr.getStartTimestampLocal();
		this.endTimestampLocal = hr.getEndTimestampLocal();
		this.maxHeartRate = hr.getMaxHeartRate();
		this.minHeartRate = hr.getMinHeartRate();
		this.restingHeartRate = hr.getRestingHeartRate();
		this.lastSevenDaysAvgRestingHeartRate = hr.getLastSevenDaysAvgRestingHeartRate();
		this.calendarDate = hr.getCalendarDate();
		this.heartRateSamples = hr.getHeartrateSamples();
	}

	public DailyHeartRate() {
	}

	public Integer getProfileId() {
		return profileId;
	}

	public void setProfileId(Integer profileId) {
		this.profileId = profileId;
	}

	public Instant getStartTimestampGMT() {
		return startTimestampGMT;
	}

	public void setStartTimestampGMT(Instant startTimestampGMT) {
		this.startTimestampGMT = startTimestampGMT;
	}

	public Instant getEndTimestampGMT() {
		return endTimestampGMT;
	}

	public void setEndTimestampGMT(Instant endTimestampGMT) {
		this.endTimestampGMT = endTimestampGMT;
	}

	public Instant getStartTimestampLocal() {
		return startTimestampLocal;
	}

	public void setStartTimestampLocal(Instant startTimestampLocal) {
		this.startTimestampLocal = startTimestampLocal;
	}

	public Instant getEndTimestampLocal() {
		return endTimestampLocal;
	}

	public void setEndTimestampLocal(Instant endTimestampLocal) {
		this.endTimestampLocal = endTimestampLocal;
	}

	public Integer getMaxHeartRate() {
		return maxHeartRate;
	}

	public void setMaxHeartRate(Integer maxHeartRate) {
		this.maxHeartRate = maxHeartRate;
	}

	public Integer getMinHeartRate() {
		return minHeartRate;
	}

	public void setMinHeartRate(Integer minHeartRate) {
		this.minHeartRate = minHeartRate;
	}

	public Integer getRestingHeartRate() {
		return restingHeartRate;
	}

	public void setRestingHeartRate(Integer restingHeartRate) {
		this.restingHeartRate = restingHeartRate;
	}

	public Integer getLastSevenDaysAvgRestingHeartRate() {
		return lastSevenDaysAvgRestingHeartRate;
	}

	public void setLastSevenDaysAvgRestingHeartRate(Integer lastSevenDaysAvgRestingHeartRate) {
		this.lastSevenDaysAvgRestingHeartRate = lastSevenDaysAvgRestingHeartRate;
	}

	public String getCalendarDate() {
		return calendarDate;
	}

	public void setCalendarDate(String calendarDate) {
		this.calendarDate = calendarDate;
	}

	public List<HeartRateSample> getHeartrateSamples() {
		return heartRateSamples;
	}

	public void setHeartrateSamples(List<HeartRateSample> heartrateSamples) {
		this.heartRateSamples = heartrateSamples;
	}

	@Override
	public int hashCode() {
		return Objects.hash(calendarDate, endTimestampGMT, endTimestampLocal, lastSevenDaysAvgRestingHeartRate,
				maxHeartRate, minHeartRate, restingHeartRate, startTimestampGMT, startTimestampLocal, profileId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DailyHeartRate other = (DailyHeartRate) obj;
		return Objects.equals(calendarDate, other.calendarDate)
				&& Objects.equals(endTimestampGMT, other.endTimestampGMT)
				&& Objects.equals(endTimestampLocal, other.endTimestampLocal)
				&& Objects.equals(lastSevenDaysAvgRestingHeartRate, other.lastSevenDaysAvgRestingHeartRate)
				&& Objects.equals(maxHeartRate, other.maxHeartRate) && Objects.equals(minHeartRate, other.minHeartRate)
				&& Objects.equals(restingHeartRate, other.restingHeartRate)
				&& Objects.equals(startTimestampGMT, other.startTimestampGMT)
				&& Objects.equals(startTimestampLocal, other.startTimestampLocal)
				&& Objects.equals(profileId, other.profileId) && Objects.equals(heartRateSamples, other.heartRateSamples);
	}
}