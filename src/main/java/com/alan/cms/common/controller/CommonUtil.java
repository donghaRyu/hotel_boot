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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="유틸리티", description="공통 유틸리티 관련 api")
@Controller
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class CommonUtil {
	
	@Autowired
	private Environment env;
	
	private static final String profiles = System.getProperty("spring.profiles.active");
	
	private static final Logger logger = LoggerFactory.getLogger(CommonUtil.class);
	
	@Operation(summary = "이미지 파일 업로드", description = "이미치 파일을 업로드한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/uploadImageFile", produces = "application/json")
	@ResponseBody
	public String uploadImageFile(@Parameter(description="이미지 파일", required=true)@RequestParam("file") MultipartFile multipartFile) {
		
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode jsonObject = mapper.createObjectNode();
		String json = "";
		String fileRoot = env.getProperty("product.images.path");
		String originalFileName = multipartFile.getOriginalFilename();	//오리지날 파일명
		String extension = originalFileName.substring(originalFileName.lastIndexOf("."));	//파일 확장자
				
		String savedFileName = UUID.randomUUID() + extension;	//저장될 파일 명
		
		File targetFile = new File(fileRoot + savedFileName);	
		
		try {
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
			FileUtils.deleteQuietly(targetFile);	//저장된 파일 삭제
			//e.printStackTrace();
		}
		return json;
	}
}
