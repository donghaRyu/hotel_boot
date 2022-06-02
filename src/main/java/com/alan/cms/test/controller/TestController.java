package com.alan.cms.test.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;

import com.alan.cms.test.service.TestServiceImpl;

@Controller
public class TestController {

	@Autowired
	Environment env;

	@Autowired
	TestServiceImpl testService;

//	@RequestMapping(value = "/test/socket", method = RequestMethod.GET)
//	public ModelAndView socket(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
//		mav.addObject("data", testService.getSocketUri(req));
//		mav.setViewName("/test/socket");
//		return mav;
//	}

}
