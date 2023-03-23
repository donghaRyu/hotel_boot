package com.alan.cms.account.controller;

import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import javax.annotation.Resource;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alan.cms.account.service.AccountServiceImpl;
import com.alan.cms.account.vo.AccountAuthVo;
import com.alan.cms.constant.Constant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@Controller
public class AuthController {

	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

	@Autowired
	AccountServiceImpl accountService;

	@Autowired
	MessageSource messageSource;

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	/**
	 * @author 김태경
	 * @param req
	 * @param memberVo
	 * @param bindingResult
	 * @return
	 * @throws Exception
	 * @desc 쿠키 값으로 회원 로그인 여부만 확인 루트(로그인) 페이지에서만 사용
	 */
	@Operation(summary = "로그인 체크", description = "쿠키 값으로 회원 로그인 여부만 확인 루트(로그인) 페이지에서만 사용")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/loginCheck", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> loginCheck(HttpServletRequest req,HttpServletResponse res, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("isLogined", false);

		Cookie [] cookies = req.getCookies();
		if(StringUtils.isEmpty(cookies)) {
			return resultMap;
		}
		String accessToken = "";

    	breakPoint : for (Cookie cookie : cookies) {
    	    if(cookie.getName().equals("accessToken")) {
    	    	accessToken = cookie.getValue();
    	    	break breakPoint;
    	    }
    	}
		if(accessToken.equals("")) {
			return resultMap;
		}

		Cookie cookie = new Cookie("accessToken",accessToken);
		cookie.setPath("/");
		cookie.setMaxAge(Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND);
		res.addCookie(cookie);

		AccountAuthVo accountAuthVo = (AccountAuthVo)valueOpsDataBase0.get(Constant.AUTH + accessToken);
    	if(!StringUtils.isEmpty(accountAuthVo)) {
    		valueOpsDataBase0.set(Constant.AUTH + accessToken, accountAuthVo, Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND, TimeUnit.SECONDS);
    		resultMap.put("isLogined", true);
    		resultMap.put("msg", messageSource.getMessage("login.sign.already", null, locale));
    		resultMap.put("accountId", accountAuthVo.getAccountId());
    	}
		return resultMap;
	}

	@RequestMapping(value = "/changeMultilang", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> changeMultilang(HttpServletRequest req,HttpServletResponse res, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		return resultMap;
	}
}
