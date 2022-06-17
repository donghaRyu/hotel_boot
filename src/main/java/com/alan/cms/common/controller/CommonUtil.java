package com.alan.cms.common.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.gson.JsonObject;

@Controller
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class CommonUtil {
	
	@Autowired
	private Environment env;
	
	private static final String profiles = System.getProperty("spring.profiles.active");
	
	private static final Logger logger = LoggerFactory.getLogger(CommonUtil.class);
	
	@RequestMapping(value="/uploadSummernoteImageFile", produces = "application/json")
	@ResponseBody
	public String uploadSummernoteImageFile(@RequestParam("file") MultipartFile multipartFile) {
		
		logger.info("file에 대한 정보 : {}",multipartFile);
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode jsonObject = mapper.createObjectNode();
		String json = "";
		String fileRoot = env.getProperty("product.images.path");
		String originalFileName = multipartFile.getOriginalFilename();	//오리지날 파일명
		String extension = originalFileName.substring(originalFileName.lastIndexOf("."));	//파일 확장자
				
		String savedFileName = UUID.randomUUID() + extension;	//저장될 파일 명
		
		File targetFile = new File(fileRoot + savedFileName);	
		
		try {
			logger.info("json 생성 시작");
			InputStream fileStream = multipartFile.getInputStream();
			FileUtils.copyInputStreamToFile(fileStream, targetFile);	//파일 저장
			if(profiles.equals("local")) {
				jsonObject.put("url", "/productImage/"+savedFileName);
			}else {
				jsonObject.put("url", env.getProperty("product.images.url")+savedFileName);
			}
			jsonObject.put("responseCode", "success");
			json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);
		} catch (IOException e) {
			logger.info("jsonObject 생성 실패");
			FileUtils.deleteQuietly(targetFile);	//저장된 파일 삭제
			logger.info("uploadSummernoteImageFile Error {}",e);
		}
		logger.info("jsonObject 생성 완료 : {}",json);
		return json;
	}
}
