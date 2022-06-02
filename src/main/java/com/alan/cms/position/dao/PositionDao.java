package com.alan.cms.position.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.position.vo.RoomBuildingTypeVo;
import com.alan.cms.position.vo.RoomFloorTypeVo;
import com.alan.cms.position.vo.RoomTypeVo;

public interface PositionDao {

	public abstract ArrayList<RoomBuildingTypeVo> selectRoomBuildingTypeList(RoomBuildingTypeVo roomBuildingTypeVo) throws SQLException;
	public abstract ArrayList<RoomFloorTypeVo> selectRoomFloorTypeList(RoomFloorTypeVo roomFloorTypeVo) throws SQLException;
	public abstract ArrayList<RoomTypeVo> selectRoomTypeList(RoomTypeVo roomTypeVo) throws SQLException;

	public abstract int updateRoomBuildingType(RoomBuildingTypeVo roomBuildingTypeVo) throws SQLException;
	public abstract int updateRoomFloorType(RoomFloorTypeVo roomFloorTypeVo) throws SQLException;
	public abstract int updateRoomType(RoomTypeVo roomTypeVo) throws SQLException;

	public abstract int insertRoomBuildingType(RoomBuildingTypeVo roomBuildingTypeVo) throws SQLException;
	public abstract int insertRoomFloorType(RoomFloorTypeVo roomFloorTypeVo) throws SQLException;
	public abstract int insertRoomType(RoomTypeVo roomTypeVo) throws SQLException;

	public abstract int deleteRoomBuildingType(RoomBuildingTypeVo roomBuildingTypeVo) throws SQLException;
	public abstract int deleteRoomFloorType(RoomFloorTypeVo roomFloorTypeVo) throws SQLException;
	public abstract int deleteRoomType(RoomTypeVo roomTypeVo) throws SQLException;

	public abstract int selectRoomCountByBuildingType(RoomBuildingTypeVo roomBuildingTypeVo) throws SQLException;
	public abstract int selectRoomCountByFloorType(RoomFloorTypeVo roomFloorTypeVo) throws SQLException;
	public abstract int selectRoomCountByRoomType(RoomTypeVo roomTypeVo) throws SQLException;

	public abstract int selectExistsBuildingTypeCount(RoomBuildingTypeVo roomBuildingTypeVo) throws SQLException;
	public abstract int selectExistsFloorTypeCount(RoomFloorTypeVo roomFloorTypeVo) throws SQLException;
	public abstract int selectExistsRoomTypeCount(RoomTypeVo roomTypeVo) throws SQLException;

}
