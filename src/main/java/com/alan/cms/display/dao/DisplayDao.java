package com.alan.cms.display.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.theme.vo.ThemeVo;

public interface DisplayDao {

	public abstract ArrayList<DisplayVo> selectDisplayList(DisplayVo displayVo) throws SQLException;
	public abstract int selectDisplayListCount(DisplayVo displayVo) throws SQLException;
	public abstract DisplayVo selectDisplayById(DisplayVo displayVo) throws SQLException;
	public abstract ArrayList<DisplayVo> selectDisplayListByCompanyId(DisplayVo displayVo) throws SQLException;
	public abstract int updateDisplay(DisplayVo displayVo) throws SQLException;
	public abstract int deleteDisplay(DisplayVo displayVo) throws SQLException;
	public abstract int deleteDisplayList(ArrayList<DisplayVo> displayVoList) throws SQLException;
	public abstract int insertDisplay(DisplayVo displayVo) throws SQLException;
	public abstract ArrayList<DisplayVo> selectDisplayListAll() throws SQLException;

	public abstract DisplayVo selectDisplayByAppKey(DisplayVo displayVo) throws SQLException;
	public abstract int updateDisplayLoginState(DisplayVo displayVo) throws SQLException;

	public abstract ArrayList<DisplayVo> selectDisplayListByThemeId(ThemeVo themeVo) throws SQLException;


}
