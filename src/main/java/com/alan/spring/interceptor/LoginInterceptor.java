package com.alan.spring.interceptor;
import java.util.concurrent.TimeUnit;

import javax.annotation.Resource;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.alan.cms.account.vo.AccountAuthVo;
import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;

public class LoginInterceptor extends HandlerInterceptorAdapter{

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;


	/**
	 * @author 김태경
	 * @desc 로그인 정보가 필요한 페이지이동의 경우  브라우저 sid 쿠키값을 가져와서 redis 세션확인후 존재할경우 요청한  url 로 이동 그외는 모두 루트 디렉토리로 이동 시킨다(로그인페이지)
	 */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

    	/**
    	 * ajax 요청 로그인 세션 검증
    	 * 성공시 해당 컨트롤러 호출
    	 * 실패시 401 error 리턴
    	 */
    	if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {

    		Cookie [] cookies = request.getCookies();
        	String accessToken = "";

        	if(StringUtils.isEmpty(cookies)) {
        		response.sendError(Constant.ERROR_401, "");
        		return false;
        	}

        	if(StringUtils.isEmpty(cookies)) {
        		response.sendError(Constant.ERROR_401, "");
        		return false;
        	}

        	breakPoint : for (Cookie cookie : cookies) {
        	    if(cookie.getName().equals("accessToken")) {
        	    	accessToken = cookie.getValue();
        	    	break breakPoint;
        	    }
        	}

        	if(accessToken.equals("")) {
        		response.sendError(Constant.ERROR_401, "");
        		return false;
        	}

        	Object o  = valueOpsDataBase0.get(Constant.AUTH + accessToken);

        	if(StringUtils.isEmpty(o)) {
        		response.sendError(Constant.ERROR_401, "");
        		return false;
        	}

        	if(!(o instanceof AccountAuthVo)) {
        		response.sendError(Constant.ERROR_401, "");
        		return false;
        	}

        	AccountAuthVo accountAuthVo = (AccountAuthVo)o;
        	AccountVo session = (AccountVo)hashOpsDataBase2.get(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountAuthVo.getAccountId()));

        	if(!StringUtils.isEmpty(session)) {
        		Cookie cookie = new Cookie("accessToken",accessToken);
    			cookie.setPath("/");
    			cookie.setMaxAge(Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND);
    			response.addCookie(cookie);
    			valueOpsDataBase0.set(Constant.AUTH + accessToken, accountAuthVo, Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND, TimeUnit.SECONDS);
        		request.setAttribute("user", session);
        		return true;
        	}else {
        		response.sendError(Constant.ERROR_401, "");
        		return false;
        	}
    	}

    	/**
    	 * 일반 요청 로그인 세션 검증
    	 * 성공시 해당 컨트롤러 호출
    	 * 실패시 로그인 페이지로 리디렉션
    	 */
    	Cookie [] cookies = request.getCookies();
    	String accessToken = "";

    	if(StringUtils.isEmpty(cookies)) {
    		response.sendRedirect("/");
    		return false;
    	}

    	breakPoint : for (Cookie cookie : cookies) {
    	    if(cookie.getName().equals("accessToken")) {
    	    	accessToken = cookie.getValue();
    	    	break breakPoint;
    	    }
    	}

    	if(accessToken.equals("")) {
    		response.sendRedirect("/");
    		return false;
    	}

    	Object o  = valueOpsDataBase0.get(Constant.AUTH + accessToken);

    	if(StringUtils.isEmpty(o)) {
    		response.sendRedirect("/");
    		return false;
    	}

    	if(!(o instanceof AccountAuthVo)) {
    		response.sendRedirect("/");
    		return false;
    	}

    	AccountAuthVo accountAuthVo = (AccountAuthVo)o;
    	AccountVo session = (AccountVo)hashOpsDataBase2.get(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountAuthVo.getAccountId()));
    	//타임아웃 갱신
    	if(!StringUtils.isEmpty(session)) {
    		Cookie cookie = new Cookie("accessToken",accessToken);
			cookie.setPath("/");
			cookie.setMaxAge(Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND);
			response.addCookie(cookie);
			valueOpsDataBase0.set(Constant.AUTH + accessToken, accountAuthVo, Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND, TimeUnit.SECONDS);
    		request.setAttribute("user", session);
    		return true;
    	}else {
    		response.sendRedirect("/");
    		return false;
    	}
    }
}