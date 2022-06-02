package com.alan.cms.menu.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.menu.vo.MenuVo;

public interface MenuService {
	public abstract HashMap<String,Object> getMenuListByAccountType(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getMenuList(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeMenu(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getSubMenuList(HttpServletRequest req, int menuId, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getModifyMenuInfo(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addMenu(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateMenu(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception;

//	public abstract HashMap<String,Object> updateMenu(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception;
//	public abstract HashMap<String,Object> getMenuByMenuLink(HttpServletRequest req, MenuVo menuVo) throws Exception;

//	public abstract HashMap<String,Object> insertMenu(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception;
//	public abstract HashMap<String, Object> getMenu(HttpServletRequest req, Locale locale, int menuId) throws Exception;
//	public abstract ArrayList<MenuVo> getMenuListAll(MenuVo menuVo)throws Exception;
}




