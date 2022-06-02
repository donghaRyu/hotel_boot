package com.alan.api.auth.service;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.ResponseEntity;

import com.alan.api.auth.vo.ApiAuthVo;
import com.alan.api.common.RestResultVo;

public interface ApiAuthService {

	public abstract ResponseEntity<RestResultVo> selectPublicKey(HttpServletRequest req, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> authExtension(HttpServletRequest req, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> accountLogin(HttpServletRequest req, HttpServletResponse res, Locale locale, ApiAuthVo apiAuthVo) throws Exception;
	public abstract ResponseEntity<RestResultVo> accountLogout(HttpServletRequest req, HttpServletResponse res, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> displayLogin(HttpServletRequest req, HttpServletResponse res, Locale locale, ApiAuthVo apiAuthVo) throws Exception;
	public abstract ResponseEntity<RestResultVo> displayLogout(HttpServletRequest req, HttpServletResponse res, Locale locale) throws Exception;


}
