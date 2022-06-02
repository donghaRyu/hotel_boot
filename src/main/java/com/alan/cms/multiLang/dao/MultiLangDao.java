package com.alan.cms.multiLang.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import org.apache.ibatis.annotations.Mapper;

import com.alan.cms.multiLang.vo.MultiLangVo;

public interface MultiLangDao {
	public abstract MultiLangVo selectMultiLangById(MultiLangVo multiLangVo) throws SQLException;
	public abstract ArrayList<MultiLangVo> selectMultiLangList(MultiLangVo multiLangVo) throws SQLException;
	public abstract int selectMultiLangListCount(MultiLangVo multiLangVo) throws SQLException;
	public abstract int insertMultiLang(MultiLangVo multiLangVo) throws SQLException;
	public abstract int updateMultiLang(MultiLangVo multiLangVo) throws SQLException;
	public abstract int deleteMultilang(MultiLangVo multiLangVo) throws SQLException;
	public abstract int checkExistsMultiLangCode(MultiLangVo multiLangVo) throws SQLException;
	public abstract ArrayList<MultiLangVo> selectAllMultiLangList() throws SQLException;
}
