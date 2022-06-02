package com.alan.cms.display.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.log.vo.DisplayLoginLogVo;

public interface DisplayService {

	public abstract HashMap<String,Object> getDisplayListTms(HttpServletRequest req, DisplayVo displayVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getDisplayListCms(HttpServletRequest req, DisplayVo displayVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeDisplayTms(HttpServletRequest req, Locale locale, DisplayVo displayVo)throws Exception;
	public abstract HashMap<String,Object> removeDisplayCms(HttpServletRequest req, Locale locale, DisplayVo displayVo)throws Exception;

	public abstract HashMap<String,Object> removeDisplayListTms(HttpServletRequest req, Locale locale, ArrayList<DisplayVo> displayVoList)throws Exception;
	public abstract HashMap<String,Object> removeDisplayListCms(HttpServletRequest req, Locale locale, ArrayList<DisplayVo> displayVoList)throws Exception;

	public abstract ArrayList<DisplayVo> getDisplayListAll()throws Exception;

	public abstract HashMap<String,Object> getDisplayTms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getDisplayTms(HttpServletRequest req, Locale locale, int dispalyId)throws Exception;

	public abstract HashMap<String,Object> getDisplayCms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getDisplayCms(HttpServletRequest req, Locale locale, int dispalyId)throws Exception;

	public abstract HashMap<String,Object> addDisplayTms(HttpServletRequest req, Locale locale, DisplayVo displayVo)throws Exception;
	public abstract HashMap<String,Object> addDisplayCms(HttpServletRequest req, Locale locale, DisplayVo displayVo)throws Exception;

	public abstract HashMap<String,Object> updateDisplayTms(HttpServletRequest req, Locale locale, DisplayVo displayVo)throws Exception;
	public abstract HashMap<String,Object> updateDisplayCms(HttpServletRequest req, Locale locale, DisplayVo displayVo)throws Exception;

	public abstract HashMap<String,Object> getRoomAndThemeByCompanyId(HttpServletRequest req, Locale locale, int companyId)throws Exception;

	/*IotLog-START*/
	public abstract HashMap<String, Object> getDisplayLogListTms(HttpServletRequest req, DisplayLoginLogVo displayLoginLogVo, Locale locale) throws Exception;
	public abstract HashMap<String, Object> getDisplayLogListCms(HttpServletRequest req, DisplayLoginLogVo displayLoginLogVo, Locale locale) throws Exception;
	/*IotLog-END*/

	public abstract HashMap<String, Object> sendResetMessage(HttpServletRequest req, HashMap<String,Object> message, Locale locale) throws Exception;
}

