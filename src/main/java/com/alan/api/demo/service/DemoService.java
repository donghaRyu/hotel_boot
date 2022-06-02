package com.alan.api.demo.service;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;

import com.alan.api.common.RestResultVo;

public interface DemoService {
	public abstract ResponseEntity<RestResultVo> getDemoThemeList(HttpServletRequest req, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getDemoTheme(HttpServletRequest req, Locale locale, int themeId) throws Exception;
}
