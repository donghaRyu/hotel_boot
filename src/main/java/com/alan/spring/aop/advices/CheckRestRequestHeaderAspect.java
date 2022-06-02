package com.alan.spring.aop.advices;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.alan.cms.account.vo.AccountAuthVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.vo.DisplayAuthVo;
import com.alan.cms.mobile.vo.MobileAuthVo;
import com.alan.spring.aop.annotations.CheckRestRequestHeader;

@Aspect
public class CheckRestRequestHeaderAspect {
	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@Around("@annotation(com.alan.spring.aop.annotations.CheckRestRequestHeader) && @annotation(target)")
    public Object checkRestRequestHeader(ProceedingJoinPoint jp , CheckRestRequestHeader target) throws Throwable {
		HttpServletRequest req = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		HttpServletResponse res = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getResponse();

		//  세션 체크및 타임아웃 갱신
		if(target.requireAccessToken()) {

			if(StringUtils.isEmpty(req.getHeader("accessToken"))){
				res.sendError(Constant.ERROR_401, "");
			}

			Object o = valueOpsDataBase0.get(Constant.AUTH + req.getHeader("accessToken"));

			System.out.println(o.toString());


			if(StringUtils.isEmpty(o)) {

				res.sendError(Constant.ERROR_401, "");
			}

			if(o instanceof AccountAuthVo) {

				AccountAuthVo accountAuth = (AccountAuthVo)o;
				valueOpsDataBase0.set(Constant.AUTH + req.getHeader("accessToken"), accountAuth, Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND, TimeUnit.SECONDS);
				req.setAttribute("user", hashOpsDataBase2.get(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountAuth.getAccountId())));

			}else if (o instanceof DisplayAuthVo) {

				DisplayAuthVo dispalyAuth = (DisplayAuthVo)o;
				valueOpsDataBase0.set(Constant.AUTH + req.getHeader("accessToken"), dispalyAuth, Constant.REDIS_AUTH_DISPLAY_SESSION_TIMEOUT_SECOND, TimeUnit.SECONDS);
				req.setAttribute("user", hashOpsDataBase2.get(Constant.REDIS_DISPLAY_CACHE, String.valueOf(dispalyAuth.getDisplayId())));

			//모바일은 방정보를 request 에 담음. 세션 갱신 X.
			}else if (o instanceof MobileAuthVo ) {

				MobileAuthVo mobileAuthVo = (MobileAuthVo)o;
				req.setAttribute("user", hashOpsDataBase2.get(Constant.REDIS_ROOM_CACHE, String.valueOf(mobileAuthVo.getRoomId())));

			}else {
				res.sendError(Constant.ERROR_401, "");
			}
		}

		//다국어 플래그 체크 및 적용
		if(target.requireMultiLanguage()) {
			if(StringUtils.isEmpty(req.getHeader("lang"))){
				res.sendError(Constant.ERROR_401, "");
				return null;
			}else {
				Object[] args = jp.getArgs();
				end : for(int i = 0; i < args.length; i++) {
					if(args[i] instanceof Locale) {
						args[i] = new Locale.Builder().setLanguage(req.getHeader("lang")).build();
						break end;
					}
				}
				Object obj = jp.proceed(args);
		    	return obj;
			}
		}else {
			Object obj = jp.proceed();
	    	return obj;
		}
    }

}
