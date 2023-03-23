package com.alan.api.demo.controller;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.alan.api.common.RestResultVo;
import com.alan.api.demo.service.DemoServiceImpl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="모바일앱 데모 api", description="데모 관련 모바일 앱 api")
@Controller
public class DemoController {
	
	@Autowired
	DemoServiceImpl demoService;
	
	@Operation(summary = "테마 데모", 
			description = "테마 데모")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/demo/themes",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getThemesAll(HttpServletRequest req, Locale locale) throws Exception{
		return demoService.getDemoThemeList(req,locale);
	}

	@Operation(summary = "특정 테마 데모", 
			description = "특정 테마 데모")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/demo/theme/{themeId}",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getTheme(HttpServletRequest req, Locale locale, 
			@Parameter(description="테마 아이디", in=ParameterIn.PATH, required=true)@PathVariable int themeId) throws Exception{
		return demoService.getDemoTheme(req, locale, themeId);
	}
}
