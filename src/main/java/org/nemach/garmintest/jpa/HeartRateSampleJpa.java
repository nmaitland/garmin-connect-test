package org.nemach.garmintest.jpa;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import org.nemach.garmintest.pojo.HeartRateSample;

@Entity(name="HeartRateSampleJpa")
@Table(name = "heart_rate_sample", uniqueConstraints={@UniqueConstraint(columnNames={"dailyheartrate_id", "time"})})
public class HeartRateSampleJpa extends HeartRateSample implements Serializable {

	private static final long serialVersionUID = -2033554766637876462L;
	private DailyHeartRateJpa dailyHeartRate;
	private Long id;
	
	public HeartRateSampleJpa() {
		super();
	}
	
	public HeartRateSampleJpa(DailyHeartRateJpa dailyHeartRate, HeartRateSample sample) {
		super(sample.getTime(), sample.getHr());
		this.dailyHeartRate = dailyHeartRate;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dailyheartrate_id")
	public DailyHeartRateJpa getDailyHeartRate() {
		return dailyHeartRate;
	}

	public void setDailyHeartRate(DailyHeartRateJpa dailyHeartRate) {
		this.dailyHeartRate = dailyHeartRate;
	}


	/**
	 * @return the hr
	 */
	@Override
	public Integer getHr() {
		return super.getHr();
	}

	/**
	 * @return the time
	 */
	@Override
	public Instant getTime() {
		return super.getTime();
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(id, dailyHeartRate);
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
		HeartRateSampleJpa other = (HeartRateSampleJpa) obj;
		return Objects.equals(id, other.id) && Objects.equals(dailyHeartRate, other.dailyHeartRate);
	}
}
