package org.nemach.garmintest.json;

import java.io.IOException;

import org.nemach.garmintest.pojo.UserInfo;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @author neil
 *
 */
public class UserInfoJsonFactory {

	private static ObjectMapper om = new Java8ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

	/**
	 * 
	 */
	public static UserInfo decode(String json) throws IOException {
		UserInfo info = om.readValue(json, UserInfo.class);
		return info;
	}
	
	/**
	 * 
	 */
	public static UserInfo decodeUserInfo(String json, UserInfo info) throws IOException {
		om.readerForUpdating(info).readValue(json);
		return info;
	}

}