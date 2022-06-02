package com.alan.cms.mobile.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.mobile.vo.MobileVo;

public interface MobileService {

	public abstract HashMap<String,Object> getMobileMenuListTms(HttpServletRequest req, MobileVo mobileVo, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getMobileMenuListCms(HttpServletRequest req, MobileVo mobileVo, Locale locale)throws Exception;
	public abstract HashMap<String,Object> removeMobileMenuTms(HttpServletRequest req, MobileVo mobileVo, Locale locale)throws Exception;
	public abstract HashMap<String,Object> removeMobileMenuCms(HttpServletRequest req, MobileVo mobileVo, Locale locale)throws Exception;
	public abstract HashMap<String,Object> updateMobileMenuProcTms(HttpServletRequest req, MobileVo mobileVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateMobileMenuProcCms(HttpServletRequest req, MobileVo mobileVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getMobileMenuTms(HttpServletRequest req, int mobileMenuId, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getMobileMenuCms(HttpServletRequest req, int mobileMenuId, Locale locale)throws Exception;
}
