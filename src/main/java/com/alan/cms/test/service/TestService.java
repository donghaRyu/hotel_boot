package com.alan.cms.test.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.log.vo.ClientNotiLogVo;
import com.alan.cms.manage.vo.ManageVo;

public interface TestService {
	public abstract HashMap<String,Object> getSocketUri(HttpServletRequest req) throws Exception;

}
