package com.alan.cms.release.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.release.vo.ReleaseVo;

public interface ReleaseDao{
	public abstract ReleaseVo selectAppReleaseById(ReleaseVo releaseVo) throws SQLException;
	public abstract ArrayList<ReleaseVo> selectAppReleaseList(ReleaseVo releaseVo) throws SQLException;
	public abstract int selectAppReleaseListCount(ReleaseVo releaseVo) throws SQLException;
	public abstract int updateAppRelease(ReleaseVo releaseVo) throws SQLException;
	public abstract int insertAppRelease(ReleaseVo releaseVo) throws SQLException;
	public abstract int deleteAppRelease(ReleaseVo releaseVo) throws SQLException;
	public abstract int checkExistsAppRelease(ReleaseVo releaseVo) throws SQLException;
	public abstract ReleaseVo selectLastAppReleaseByCompany(ReleaseVo releaseVo) throws SQLException;
}
