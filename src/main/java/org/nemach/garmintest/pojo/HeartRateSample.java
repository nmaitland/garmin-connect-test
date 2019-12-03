package org.nemach.garmintest.pojo;

import java.time.Instant;
import java.util.Objects;

public class HeartRateSample {

	private Integer hr;
	private Instant time;

	public HeartRateSample(Instant time, int hr) {
		this.time = time;
		this.hr = hr;
	}

	public HeartRateSample() {
	}

	/**
	 * @return the hr
	 */
	public Integer getHr() {
		return hr;
	}

	/**
	 * @param hr the hr to set
	 */
	public void setHr(Integer hr) {
		this.hr = hr;
	}

	/**
	 * @return the time
	 */
	public Instant getTime() {
		return time;
	}

	/**
	 * @param time the time to set
	 */
	public void setTime(Instant time) {
		this.time = time;
	}

	@Override
	public int hashCode() {
		return Objects.hash(hr, time);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		HeartRateSample other = (HeartRateSample) obj;
		return Objects.equals(hr, other.hr) && Objects.equals(time, other.time);
	}
}
