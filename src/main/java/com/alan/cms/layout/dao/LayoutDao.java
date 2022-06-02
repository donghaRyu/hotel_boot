package com.alan.cms.layout.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.layout.vo.LayoutVo;

public interface LayoutDao {
	public abstract int selectLayoutListCount(LayoutVo layoutVo) throws SQLException;
	public abstract ArrayList<LayoutVo> selectLayoutList(LayoutVo layoutVo) throws SQLException;
	public abstract LayoutVo selectLayout(LayoutVo layoutVo) throws SQLException;
	public abstract LayoutVo selectLayoutByTemplateCode(LayoutVo layoutVo) throws SQLException;
	public abstract int insertLayout(LayoutVo layoutVo) throws SQLException;
	public abstract int updateLayout(LayoutVo layoutVo) throws SQLException;
	public abstract ArrayList<LayoutVo> selectLayoutIdListAll(LayoutVo layoutVo) throws SQLException;
}


