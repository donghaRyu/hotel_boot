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

@Controller
public class DemoController {
	
	@Autowired
	DemoServiceImpl demoService;
	
	@GetMapping(path = "/demo/themes",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getThemesAll(HttpServletRequest req, Locale locale) throws Exception{
		return demoService.getDemoThemeList(req,locale);
	}

	@GetMapping(path = "/demo/theme/{themeId}",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getTheme(HttpServletRequest req, Locale locale, @PathVariable int themeId) throws Exception{
		return demoService.getDemoTheme(req, locale, themeId);
	}
}
