package com.alan.cms.layout.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.layout.vo.LayoutVo;

public interface LayoutService {
	public abstract HashMap<String,Object> getLayoutList(HttpServletRequest req, LayoutVo layoutVo,Locale locale) throws Exception;
	public abstract HashMap<String,Object> getLayout(HttpServletRequest req, LayoutVo layoutVo) throws Exception;
	public abstract HashMap<String,Object> addLayout(HttpServletRequest req, LayoutVo layoutVo,Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateLayout(HttpServletRequest req, LayoutVo layoutVo,Locale locale) throws Exception;
	public abstract HashMap<String,Object> getLayoutByCode(HttpServletRequest req,LayoutVo layoutVo) throws Exception;
	public abstract HashMap<String,Object> getLayoutTemplatePageType(HttpServletRequest req,LayoutVo layoutVo, Locale locale) throws Exception;
}
