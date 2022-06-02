package com.alan.cms.test.service;

import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.websocket.properties"})
public class TestServiceImpl implements TestService {

	@Autowired
	private Environment env;

	@Override
	public HashMap<String, Object> getSocketUri(HttpServletRequest req) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		return resultMap;
	}



}
