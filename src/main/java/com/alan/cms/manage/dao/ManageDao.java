package com.alan.cms.manage.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.log.vo.NoticeLogVo;
import com.alan.cms.manage.vo.ManageVo;

public interface ManageDao {
	public abstract ArrayList<ManageVo> selectRoomList(ManageVo manageVo) throws SQLException;
	public abstract ArrayList<ManageVo> selectRoomListByRoomBuildingTypeId(ManageVo manageVo) throws SQLException;
	public abstract ManageVo selectRoom(ManageVo manageVo) throws SQLException;
	public abstract int updateRoomUserInfo(ManageVo manageVo) throws SQLException;
	public abstract ManageVo selectDefaultRoomBuildingType(ManageVo manageVo) throws SQLException;
	public abstract ArrayList<ManageVo> selectRoomBuildingTypeList(ManageVo manageVo) throws SQLException;
	public abstract ArrayList<ManageVo> selectRoomNotiBeingProcessedList(ManageVo manageVo) throws SQLException;
	public abstract int selectRoomNotiBeingProcessedListCount(ManageVo manageVo) throws SQLException;
	public abstract ArrayList<NoticeLogVo> selectNoticeListGroupBy(NoticeLogVo noticeLogVo) throws SQLException;
}
