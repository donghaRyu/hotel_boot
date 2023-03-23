package com.alan.api.mobile.controller;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.alan.api.common.RestResultVo;
import com.alan.api.mobile.service.ApiMobileServiceImpl;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="모바일앱 api", description="모바일 앱 api")
@RestController
public class ApiMobileController {

	@Autowired
	ApiMobileServiceImpl apiMobileService;


	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 모바일 메뉴 리스트 가져오기
	 */
	@GetMapping(path = "/api/mobile/menu", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getMobileMenu(HttpServletRequest req,Locale locale) throws Exception{
		return apiMobileService.getMobileMenu(req,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mobileMenuId
	 * @return
	 * @throws Exception
	 * @desc 모바일 메뉴 상세 정보 가져오기
	 */
	@GetMapping(path = "/api/mobile/resource/{mobileMenuId}", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getMobileResource(HttpServletRequest req,Locale locale, @PathVariable int mobileMenuId) throws Exception{
		return apiMobileService.getMobileResource(req,locale,mobileMenuId);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 모바일 로그인 처리
	 */
	@GetMapping(path = "/api/mobile/test/login", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> testLogin(HttpServletRequest req,Locale locale) throws Exception{
		return apiMobileService.testLogin(req, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 모바일 객실 정보 가져오기
	 */
	@GetMapping(path = "/api/mobile/roomInfo",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getRoomInfo(HttpServletRequest req,Locale locale) throws Exception{
		return apiMobileService.getRoomInfo(req, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 모바일 iot 정보 가져오기
	 */
	@GetMapping(path = "/api/mobile/iotInfo",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getIotInfo(HttpServletRequest req,Locale locale) throws Exception{
		return apiMobileService.getIotInfo(req, locale);
	}
}
