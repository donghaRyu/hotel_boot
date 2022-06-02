package com.alan.cms.log.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.log.vo.AccountLoginLogVo;
import com.alan.cms.log.vo.DisplayLoginLogVo;
import com.alan.cms.log.vo.IotLogVo;
import com.alan.cms.log.vo.NoticeLogVo;
import com.alan.cms.log.vo.RoomNotiLogVo;
import com.alan.cms.room.vo.RoomVo;

public interface LogDao {
	public abstract int insertAccountLoginLog(AccountLoginLogVo accountLoginLogVo) throws Exception;
	public abstract int selectAccountLoginLogListCount(AccountLoginLogVo accountLoginLogVo) throws SQLException;
	public abstract ArrayList<AccountLoginLogVo> selectAccountLoginLogList(AccountLoginLogVo accountLoginLogVo) throws SQLException;

	public abstract int insertDisplayLoginLog(DisplayLoginLogVo displayLoginLogVo) throws Exception;
	public abstract int selectDisplayLoginLogListCount(DisplayLoginLogVo displayLoginLogVo) throws SQLException;
	public abstract ArrayList<DisplayLoginLogVo> selectDisplayLoginLogList(DisplayLoginLogVo displayLoginLogVo) throws SQLException;

	public abstract int insertRoomNotiLog(RoomNotiLogVo roomNotiLogVo) throws SQLException;
	public abstract int updateRoomNotiLog(RoomNotiLogVo roomNotiLogVo) throws SQLException;
	public abstract int selectRoomNotiLogListCount(RoomNotiLogVo roomNotiLogVo) throws SQLException;
	public abstract ArrayList<RoomNotiLogVo> selectRoomNotiLogList(RoomNotiLogVo roomNotiLogVo) throws SQLException;
	public abstract int deleteRoomNotiLogByRoomId(RoomNotiLogVo roomNotiLogVo) throws SQLException;
	public abstract int deleteRoomNotiLogListByRoomId(ArrayList<RoomVo> roomVoList) throws SQLException;

	public abstract int selectIotLogListCount(IotLogVo iotLogVo) throws SQLException;
	public abstract ArrayList<IotLogVo> selectIotLogList(IotLogVo iotLogVo) throws SQLException;

	public abstract int selectNoticeLogListCount(NoticeLogVo noticeLogVo) throws SQLException;
	public abstract ArrayList<NoticeLogVo> selectNoticeLogList(NoticeLogVo noticeLogVo) throws SQLException;

}
