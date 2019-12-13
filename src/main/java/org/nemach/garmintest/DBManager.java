package org.nemach.garmintest;

public interface DBManager {

	Boolean exists();
	Boolean drop() throws InterruptedException;
	void create() throws Exception;
}
