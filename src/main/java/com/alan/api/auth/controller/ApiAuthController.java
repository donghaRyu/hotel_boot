package com.alan.api.auth.controller;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alan.api.auth.service.ApiAuthServiceImpl;
import com.alan.api.auth.vo.ApiAuthVo;
import com.alan.api.common.RestResultVo;

@RestController
public class ApiAuthController {

	@Autowired
	ApiAuthServiceImpl apiAuthService;

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc rsa 키발급  api ( 인증 공통 )
	 */
	@GetMapping(path = "/api/auth/rsa", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getRsa(HttpServletRequest req,Locale locale) throws Exception{
		return apiAuthService.selectPublicKey(req,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 인증 세션 연장 ( 인증 공통 )
	 */
	@GetMapping(path = "/api/auth/extension", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> authExtension(HttpServletRequest req,Locale locale) throws Exception{
		return apiAuthService.authExtension(req,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param res
	 * @param locale
	 * @param apiAuthVo
	 * @return
	 * @throws Exception
	 * @desc 관리자 웹, 메이드 앱 로그인
	 */
	@PostMapping(path = "/api/account/login", consumes=MediaType.APPLICATION_JSON_UTF8_VALUE,  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> accountLogin(HttpServletRequest req,HttpServletResponse res, Locale locale, @RequestBody ApiAuthVo apiAuthVo) throws Exception{
		return apiAuthService.accountLogin(req, res, locale, apiAuthVo);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param res
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 관리자 웹, 메이드 앱 로그 아웃
	 */
	@GetMapping(path = "/api/account/logout", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> accountLogout(HttpServletRequest req, HttpServletResponse res,Locale locale) throws Exception{
		return apiAuthService.accountLogout(req,res,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param res
	 * @param locale
	 * @param apiAuthVo
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 로그인 ( 셋탑, 객실 테블릿 )
	 */
	@PostMapping(path = "/api/display/login", consumes=MediaType.APPLICATION_JSON_UTF8_VALUE,  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> displayLogin(HttpServletRequest req,HttpServletResponse res, Locale locale, @RequestBody ApiAuthVo apiAuthVo) throws Exception{
		return apiAuthService.displayLogin(req, res, locale, apiAuthVo);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param res
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 로그 아웃 ( 셋탑, 객실 테블릿 )
	 */
	@GetMapping(path = "/api/display/logout", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> displayLogout(HttpServletRequest req, HttpServletResponse res,Locale locale) throws Exception{
		return apiAuthService.displayLogout(req,res,locale);
	}



}