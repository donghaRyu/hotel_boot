package com.alan.cms.code.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.code.vo.AccountTypeVo;
import com.alan.cms.code.vo.AppTypeVo;
import com.alan.cms.code.vo.DisplayTypeVo;
import com.alan.cms.code.vo.ResourceTypeVo;

public interface CodeService {
	public abstract HashMap<String,Object> getCodeData(HttpServletRequest req, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getAccountTypeCodeList() throws Exception;
	public abstract HashMap<String,Object> getAccountTypeCodeList(HttpServletRequest req, AccountTypeVo accountTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> modifyAccountType(HttpServletRequest req, AccountTypeVo accountTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeAccountTypeCode(HttpServletRequest req, AccountTypeVo accountTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addAccountTypeCode(HttpServletRequest req, AccountTypeVo accountTypeVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getAppTypeCodeList() throws Exception;
	public abstract HashMap<String,Object> getAppTypeCodeList(HttpServletRequest req, AppTypeVo appTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> modifyAppType(HttpServletRequest req, AppTypeVo appTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeAppTypeCode(HttpServletRequest req, AppTypeVo appTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addAppTypeCode(HttpServletRequest req, AppTypeVo appTypeVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getDisplayTypeCodeList() throws Exception;
	public abstract HashMap<String,Object> getDisplayTypeCodeList(HttpServletRequest req, DisplayTypeVo displayTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> modifyDisplayType(HttpServletRequest req, DisplayTypeVo displayTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeDisplayTypeCode(HttpServletRequest req, DisplayTypeVo displayTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addDisplayTypeCode(HttpServletRequest req, DisplayTypeVo displayTypeVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getResourceTypeList() throws Exception;
	public abstract HashMap<String,Object> getResourceTypeList(HttpServletRequest req, ResourceTypeVo resourceTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> modifyResourceType(HttpServletRequest req, ResourceTypeVo resourceTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeResourceTypeCode(HttpServletRequest req, ResourceTypeVo resourceTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addResourceTypeCode(HttpServletRequest req, ResourceTypeVo resourceTypeVo, Locale locale) throws Exception;




}

