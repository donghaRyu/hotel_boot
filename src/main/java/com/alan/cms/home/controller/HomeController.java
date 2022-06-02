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
