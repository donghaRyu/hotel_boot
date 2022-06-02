package com.alan.cms.theme.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.theme.vo.ThemeVo;

public interface ThemeDao {
	public abstract int insertTheme(ThemeVo themeVo) throws SQLException;
	public abstract int updateTheme(ThemeVo themeVo) throws SQLException;
	public abstract int selectThemeListCount(ThemeVo themeVo) throws SQLException;
	public abstract ArrayList<ThemeVo> selectThemeList(ThemeVo themeVo) throws SQLException;
	public abstract ArrayList<ThemeVo> selectThemeNameIdList(ThemeVo themeVo) throws SQLException;
	public abstract ThemeVo selectTheme(ThemeVo themeVo) throws SQLException;
	public abstract int deleteTheme(ThemeVo themeVo) throws SQLException;
	public abstract ArrayList<ThemeVo> selectThemeListByCompanyId(ThemeVo themeVo) throws SQLException;
	public abstract ArrayList<ThemeVo> selectThemeResourceListByCompanyId(ThemeVo themeVo) throws SQLException;
}

