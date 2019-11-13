package org.nemach.garmintest;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Java8ObjectMapper extends ObjectMapper {
	/**
	 * 
	 */
	private static final long serialVersionUID = -2865923488278421709L;

	public Java8ObjectMapper() {
		this.findAndRegisterModules();
	}

}
