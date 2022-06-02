package com.alan.cms.mobile.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.mobile.vo.MobileResourceVo;
import com.alan.cms.mobile.vo.MobileVo;

public interface MobileDao {
	public abstract int selectMobileMenuListCount(MobileVo mobileVo) throws SQLException;
	public abstract ArrayList<MobileVo> selectMobileMenuList(MobileVo mobileVo) throws SQLException;
	public abstract ArrayList<MobileVo> selectMobileMenuListByMultiLang(MobileVo mobileVo) throws SQLException;
	public abstract MobileVo selectMobileMenu(MobileVo mobileVo) throws SQLException;
	public abstract int deleteMobileMenu(MobileVo mobileVo) throws SQLException;
	public abstract int updateMobileMenu(MobileVo mobileVo) throws SQLException;
	public abstract int insertMobileMenu(MobileVo mobileVo) throws SQLException;
	public abstract ArrayList<MobileResourceVo> selectMobileMenuResourceList(MobileVo mobileVo) throws SQLException;
	public abstract ArrayList<MobileResourceVo> selectMobileMenuResourceListByMultiLang(MobileVo mobileVo) throws SQLException;
	public abstract int updateMobileMenuResourceList(ArrayList<MobileResourceVo> mobileResourceVoList) throws SQLException;
	public abstract int deleteMobileMenuResourceList(ArrayList<MobileResourceVo> mobileResourceVoList) throws SQLException;
	public abstract int insertMobileMenuResourceList(ArrayList<MobileResourceVo> mobileResourceVoList) throws SQLException;
	public abstract int deleteMobileMenuResourceListByMobileMenuId(int mobileMenuId) throws SQLException;




}
