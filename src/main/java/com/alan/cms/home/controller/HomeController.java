package com.alan.cms.home.controller;

import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="Main", description="메인페에지, 로그인페이지 관련 api")
@Controller
public class HomeController {

	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

	@Resource(name="redisTemplateDataBase1")
	private ListOperations<String, String> listOpsDataBase1;


	/**
	 * 로그인 페이지로 이동
	 * @author 김태경
	 * @param req
	 * @param res
	 * @return
	 * @throws Exception
	 *
	 */
	@Operation(summary = "로그인 페이지로 이동", 
			description = "로그인 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String login(HttpServletRequest req, HttpServletResponse res) throws Exception{
		return "/home/login";
	}

	/**
	 * @author 메인페이지로 이동
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 */
	@Operation(summary = "메인 페이지로 이동", 
			description = "메인 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/main", method = RequestMethod.GET)
	public String main(HttpServletRequest req, Locale locale) throws Exception{
		return "/home/main";
	}
	/* 디자인 템플릿 경로 */
	@RequestMapping(value = "/design/templateMap", method = RequestMethod.GET)
	public String designTemplate(HttpServletRequest req) throws Exception{





		return "/design/templateMap";
	}

	@RequestMapping(value = "/design/blank", method = RequestMethod.GET)
	public String designBlank(HttpServletRequest req) throws Exception{
		return "/design/blank";
	}

	@RequestMapping(value = "/design/chart", method = RequestMethod.GET)
	public String designChart(HttpServletRequest req) throws Exception{
		return "/design/chart";
	}

	@RequestMapping(value = "/design/index", method = RequestMethod.GET)
	public String designIndex(HttpServletRequest req) throws Exception{
		return "/design/index";
	}

	@RequestMapping(value = "/design/login", method = RequestMethod.GET)
	public String designLogin(HttpServletRequest req) throws Exception{
		return "/design/login";
	}

	@RequestMapping(value = "/design/notFound", method = RequestMethod.GET)
	public String designNotfound(HttpServletRequest req) throws Exception{
		return "/design/notFound";
	}

	@RequestMapping(value = "/design/register", method = RequestMethod.GET)
	public String designRegister(HttpServletRequest req) throws Exception{
		return "/design/register";
	}
}
