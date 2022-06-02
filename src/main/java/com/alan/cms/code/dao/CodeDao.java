package com.alan.cms.code.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.code.vo.AccountTypeVo;
import com.alan.cms.code.vo.AppTypeVo;
import com.alan.cms.code.vo.DisplayTypeVo;
import com.alan.cms.code.vo.ResourceTypeVo;

public interface CodeDao {
	//관리자 타입 코드
	public abstract ArrayList<AccountTypeVo> selectAccountTypeList(AccountTypeVo accountTypeVo) throws SQLException;
	public abstract ArrayList<AccountTypeVo> selectAccountTypeListAll(AccountTypeVo accountTypeVo) throws SQLException;
	public abstract int updateAccountType(AccountTypeVo accountTypeVo) throws SQLException;
	public abstract int deleteAccountType(AccountTypeVo accountTypeVo) throws SQLException;
	public abstract int insertAccountType(AccountTypeVo accountTypeVo) throws SQLException;

	//배포앱 타입 코드
	public abstract ArrayList<AppTypeVo> selectAppTypeList(AppTypeVo appTypeVo) throws SQLException;
	public abstract ArrayList<AppTypeVo> selectAppTypeListAll(AppTypeVo appTypeVo) throws SQLException;
	public abstract int updateAppType(AppTypeVo appTypeVo) throws SQLException;
	public abstract int deleteAppType(AppTypeVo appTypeVo) throws SQLException;
	public abstract int insertAppType(AppTypeVo appTypeVo) throws SQLException;

	//디스플레이 타입 코드
	public abstract ArrayList<DisplayTypeVo> selectDisplayTypeList(DisplayTypeVo displayTypeVo) throws SQLException;
	public abstract ArrayList<DisplayTypeVo> selectDisplayTypeListAll(DisplayTypeVo displayTypeVo) throws SQLException;
	public abstract int updateDisplayType(DisplayTypeVo displayTypeVo) throws SQLException;
	public abstract int deleteDisplayType(DisplayTypeVo displayTypeVo) throws SQLException;
	public abstract int insertDisplayType(DisplayTypeVo displayTypeVo) throws SQLException;

	//파일 타입 코드
	public abstract ArrayList<ResourceTypeVo> selectResourceTypeList(ResourceTypeVo resourceTypeVo) throws SQLException;
	public abstract ArrayList<ResourceTypeVo> selectResourceTypeListAll(ResourceTypeVo resourceTypeVo) throws SQLException;
	public abstract int updateResourceType(ResourceTypeVo resourceTypeVo) throws SQLException;
	public abstract int deleteResourceType(ResourceTypeVo resourceTypeVo) throws SQLException;
	public abstract int insertResourceType(ResourceTypeVo resourceTypeVo) throws SQLException;




}

