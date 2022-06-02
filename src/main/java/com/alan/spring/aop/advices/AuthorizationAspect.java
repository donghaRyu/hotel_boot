package com.alan.spring.aop.advices;

import javax.servlet.http.HttpServletRequest;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.spring.exception.MyBusinessException;

@Aspect
public class AuthorizationAspect {
    /**
     * @author 김태경
     * @param jp
     * @param target
     * @throws Exception
     * @desc 에노테이션의 명시된 (1:통합관리자,2:가맹점관리자) 리스트에 포함되지 않는 유저를 필터한다.
      */
    @Before("@annotation(com.alan.spring.aop.annotations.CheckUser) && @annotation(target)")
    public void checkUser(JoinPoint jp, CheckUser target) throws Exception {
    	HttpServletRequest req = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        AccountVo session = (AccountVo)req.getAttribute("user");
        int[] list = target.checkUser();
        if(StringUtils.isEmpty(list)) {
        	throw new MyBusinessException("",Constant.ERROR_404);
        }
        boolean result = false;
        loop: for(int i = 0; i < list.length; i++) {
        	if(session.getAccountTypeId() == list[i]) {
        		result = true;
        		break loop;
        	}
        }
        if(!result) {
        	throw new MyBusinessException("",Constant.ERROR_404);
        }
    }
}
