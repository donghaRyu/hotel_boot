package com.alan.cms.multiLang.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.multiLang.vo.MultiLangVo;

public interface MultiLangService {
	public abstract HashMap<String,Object> getMultiLangList(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getMultiLangInfo(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addMultiLang(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> modifyMultiLang(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeMultiLang(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale) throws Exception;
}
