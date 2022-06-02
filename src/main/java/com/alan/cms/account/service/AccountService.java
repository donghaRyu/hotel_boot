package com.alan.cms.account.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.log.vo.AccountLoginLogVo;

public interface AccountService {

	public abstract HashMap<String,Object> getAccountListTms(HttpServletRequest req, AccountVo AccountVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getAccountListCms(HttpServletRequest req, AccountVo AccountVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> selectAccountByIdTms(HttpServletRequest req, AccountVo AccountVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> selectAccountByIdCms(HttpServletRequest req, AccountVo AccountVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> updateAccountTms(HttpServletRequest req, AccountVo AccountVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateAccountCms(HttpServletRequest req, AccountVo AccountVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addAccountTms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addAccountCms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeAccountTms(HttpServletRequest req, AccountVo AccountVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeAccountCms(HttpServletRequest req, AccountVo AccountVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getAccountTypeList() throws Exception;
	public abstract HashMap<String,Object> getAccountTypeList(HttpServletRequest req, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getLoginLogListTms(HttpServletRequest req, AccountLoginLogVo accountLoginLogVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getLoginLogListCms(HttpServletRequest req, AccountLoginLogVo accountLoginLogVo, Locale locale) throws Exception;


	public ArrayList<AccountVo> getAccountListAll() throws Exception;

}
