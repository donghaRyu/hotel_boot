package com.alan.cms.theme.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.layout.vo.LayoutVo;
import com.alan.cms.theme.vo.ThemeVo;

public interface ThemeService {
	public abstract HashMap<String,Object> getThemeModifyInfoTms(HttpServletRequest req,CompanyVo companyVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getThemeModifyInfoCms(HttpServletRequest req, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addThemeTms(HttpServletRequest req, Locale locale, ThemeVo themeVo)throws Exception;
	public abstract HashMap<String,Object> addThemeCms(HttpServletRequest req, Locale locale, ThemeVo themeVo)throws Exception;

	public abstract HashMap<String,Object> updateTheme(HttpServletRequest req, Locale locale, ThemeVo themeVo)throws Exception;

	public abstract HashMap<String,Object> getThemeListTms(HttpServletRequest req, ThemeVo themeVo, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getThemeListCms(HttpServletRequest req, ThemeVo themeVo, Locale locale)throws Exception;

	public abstract HashMap<String,Object> getThemeTms(HttpServletRequest req, ThemeVo themeVo,CompanyVo companyVo, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getThemeCms(HttpServletRequest req, ThemeVo themeVo, Locale locale)throws Exception;

	public abstract HashMap<String,Object> removeTheme(HttpServletRequest req, Locale locale, ThemeVo themeVo)throws Exception;
	public abstract HashMap<String,Object> getLayoutByCompanyTypeTms(HttpServletRequest req, Locale locale, LayoutVo layoutVo )throws Exception;
	public abstract HashMap<String,Object> getLayoutByCompanyTypeCms(HttpServletRequest req, Locale locale, LayoutVo layoutVo )throws Exception;
	public abstract HashMap<String, Object> addThemeResource(MultipartHttpServletRequest mRequest, HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
}
