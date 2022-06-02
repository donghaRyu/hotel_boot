package com.alan.api.mobile.service;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;

import com.alan.api.common.RestResultVo;

public interface ApiMobileService {
	public abstract ResponseEntity<RestResultVo> testLogin(HttpServletRequest req,Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getMobileMenu(HttpServletRequest req,Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getMobileResource(HttpServletRequest req,Locale locale, int mobileMenuId) throws Exception;
	public abstract ResponseEntity<RestResultVo> getRoomInfo(HttpServletRequest req, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getIotInfo(HttpServletRequest req, Locale locale) throws Exception;
}
