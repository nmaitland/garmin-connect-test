package org.nemach.garmintest.jpa;

import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import org.nemach.garmintest.pojo.DailyHeartRate;
import org.nemach.garmintest.pojo.HeartRateSample;

@Entity(name="DailyHeartRateJpa")
@Table(name = "daily_heart_rate", uniqueConstraints = {
		@UniqueConstraint(columnNames = { "profileId", "startTimestampGMT" }) })
public class DailyHeartRateJpa extends DailyHeartRate implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2757959125651869401L;
	private Long id;

	private List<HeartRateSampleJpa> heartrateSamplesJpa = new ArrayList<>();

	public DailyHeartRateJpa() {
	}

	/*
	 * NOTE: Really shallow copy!! Deliberate as this is just for JPA shadow copy
	 */
	public DailyHeartRateJpa(DailyHeartRate hr) {
		if(hr.getClass() != DailyHeartRate.class) {
			throw new RuntimeException("Wrong class!!");
		}
		setProfileId(hr.getProfileId());
		setStartTimestampGMT(hr.getStartTimestampGMT());
		setEndTimestampGMT(hr.getEndTimestampGMT());
		setStartTimestampLocal(hr.getStartTimestampLocal());
		setEndTimestampLocal(hr.getEndTimestampLocal());
		setMaxHeartRate(hr.getMaxHeartRate());
		setMinHeartRate(hr.getMinHeartRate());
		setRestingHeartRate(hr.getRestingHeartRate());
		setLastSevenDaysAvgRestingHeartRate(hr.getLastSevenDaysAvgRestingHeartRate());
		setCalendarDate(hr.getCalendarDate());
		initialiseHeartrateSamples(hr.getHeartrateSamples());
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the userProfilePK
	 */
	@Override
	public Integer getProfileId() {
		return super.getProfileId();
	}

	/**
	 * @return the startTimestampGMT
	 */
	@Override
	public Instant getStartTimestampGMT() {
		return super.getStartTimestampGMT();
	}

	@Override
	public Instant getEndTimestampGMT() {
		return super.getEndTimestampGMT();
	}

	@Override
	public Instant getStartTimestampLocal() {
		return super.getStartTimestampLocal();
	}

	@Override
	public Instant getEndTimestampLocal() {
		return super.getEndTimestampLocal();
	}

	@Override
	public Integer getMaxHeartRate() {
		return super.getMaxHeartRate();
	}

	@Override
	public Integer getMinHeartRate() {
		return super.getMinHeartRate();
	}

	@Override
	public Integer getRestingHeartRate() {
		return super.getRestingHeartRate();
	}

	@Override
	public Integer getLastSevenDaysAvgRestingHeartRate() {
		return super.getLastSevenDaysAvgRestingHeartRate();
	}

	@Override
	public String getCalendarDate() {
		return super.getCalendarDate();
	}

	@OneToMany(mappedBy = "dailyHeartRate", cascade = CascadeType.ALL)
	public List<HeartRateSampleJpa> getHeartrateSamplesJpa() {
		return heartrateSamplesJpa;
	}

	@SuppressWarnings("unused")
	private void setHeartrateSamplesJpa(List<HeartRateSampleJpa> heartRateSamples) {
		heartrateSamplesJpa = heartRateSamples;
	}

	private void initialiseHeartrateSamples(List<HeartRateSample> heartRateSamples) {
		for (HeartRateSample s : heartRateSamples) {
			heartrateSamplesJpa.add(new HeartRateSampleJpa(this, s));
		}
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(heartrateSamplesJpa, id);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		DailyHeartRateJpa other = (DailyHeartRateJpa) obj;
		return Objects.equals(heartrateSamplesJpa, other.heartrateSamplesJpa) && Objects.equals(id, other.id);
	}
}