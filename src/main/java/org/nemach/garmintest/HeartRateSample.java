package org.nemach.garmintest;

import java.time.Instant;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

@Entity
public class HeartRateSample {
	private Integer userProfilePK;
	private Integer hr;
	private Instant time;

	@Transient
	@Id
	public Integer getUserProfilePK() {
		return userProfilePK;
	}
	public void setUserProfilePK(Integer userProfilePK) {
		this.userProfilePK = userProfilePK;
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
	@Id
	public Instant getTime() {
		return time;
	}
	/**
	 * @param time the time to set
	 */
	public void setTime(Instant time) {
		this.time = time;
	}
	
}
