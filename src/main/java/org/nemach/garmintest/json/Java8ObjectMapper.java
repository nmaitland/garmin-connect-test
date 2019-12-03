package org.nemach.garmintest.json;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Java8ObjectMapper extends ObjectMapper {
	/**
	 * Make sure that the Java8 time and date module is loaded 
	 */
	private static final long serialVersionUID = -2865923488278421709L;

	public Java8ObjectMapper() {
		this.findAndRegisterModules();
	}

}
