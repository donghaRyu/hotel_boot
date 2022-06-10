package com.alan.cms.company.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.company.vo.CompanyVo;

public interface CompanyService {
	public abstract HashMap<String,Object> addCompany(HttpServletRequest req, CompanyVo companyVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateCompany(HttpServletRequest req, CompanyVo companyVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> selectCompanyTypeList(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> selectTreeCompanyList(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> selectCompanyList(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeCompany(HttpServletRequest req, CompanyVo companyVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateCompanyGroup(HttpServletRequest req, CompanyVo companyVo, Locale locale) throws Exception;
	public HashMap<String,Object> getCompanyIdList(Locale locale) throws Exception;
}
