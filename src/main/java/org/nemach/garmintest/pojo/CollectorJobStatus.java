package org.nemach.garmintest.pojo;

import java.time.Instant;

public class CollectorJobStatus {
	
	protected Integer profileId;
	protected String tableName;
	protected Instant date;
	protected CollectionStatus status;
	protected Instant lastChange;
	
	public static enum CollectionStatus {
		WAITING,
		WORKING,
		FAILED,
		EMPTY,
		COLLECTED
	}

	/**
	 * @return the profileId
	 */
	public Integer getProfileId() {
		return profileId;
	}



	/**
	 * @param profileId the profileId to set
	 */
	public void setProfileId(Integer profileId) {
		this.profileId = profileId;
	}



	/**
	 * @return the tableName
	 */
	public String getTableName() {
		return tableName;
	}



	/**
	 * @param tableName the tableName to set
	 */
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}



	/**
	 * @return the date
	 */
	public Instant getDate() {
		return date;
	}



	/**
	 * @param date the date to set
	 */
	public void setDate(Instant date) {
		this.date = date;
	}



	/**
	 * @return the status
	 */
	public CollectionStatus getStatus() {
		return status;
	}



	/**
	 * @param status the status to set
	 */
	public void setStatus(CollectionStatus status) {
		this.status = status;
	}



	/**
	 * @return the lastChange
	 */
	public Instant getLastChange() {
		return lastChange;
	}



	/**
	 * @param lastChange the lastChange to set
	 */
	public void setLastChange(Instant lastChange) {
		this.lastChange = lastChange;
	}
}
