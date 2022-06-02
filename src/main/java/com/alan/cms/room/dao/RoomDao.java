package com.alan.cms.room.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.room.vo.RoomVo;
import com.alan.cms.theme.vo.ThemeVo;

/**
 * @author 김태경
 * @return RoomVo 또는 ArrayList<RoomVo> 또는 업데이트 성공 실패 결과 리턴
 * @version 1.0
 * @description RoomMapper.xml 에서 구현해야 하는 인터페이스
 */
public interface RoomDao {
	public abstract RoomVo selectRoom(RoomVo roomVo) throws SQLException;
	public abstract int updateRoom(RoomVo roomVo) throws SQLException;
	public abstract int deleteRoom(RoomVo roomVo) throws SQLException;
	public abstract int deleteRoomList(ArrayList<RoomVo> roomVoList) throws SQLException;
	public abstract int insertRoom(RoomVo roomVo) throws SQLException;
	public abstract ArrayList<RoomVo> selectRoomList(RoomVo roomVo) throws SQLException;
	public abstract int selectRoomListCount(RoomVo roomVo) throws SQLException;
	public abstract int updateRoomList(ArrayList<RoomVo> roomVoList) throws SQLException;
	public abstract ArrayList<RoomVo> selectRoomListByCompanyId(RoomVo roomVo) throws SQLException;
	public abstract ArrayList<RoomVo> selectRoomListAll() throws SQLException;
	public abstract RoomVo selectRoomByRoomId(RoomVo roomVo) throws SQLException;
	public abstract ArrayList<RoomVo> selectRoomListByType(RoomVo roomVo) throws SQLException;
	public abstract ArrayList<RoomVo> selectRoomListByThemeId(ThemeVo themeVo) throws SQLException;
}
