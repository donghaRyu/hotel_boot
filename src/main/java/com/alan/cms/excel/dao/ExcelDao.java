package com.alan.cms.excel.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.iot.vo.IotControllerVo;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotReceiverVo;
import com.alan.cms.room.vo.RoomVo;
import com.alan.mall.shopping.vo.ProductVo;

public interface ExcelDao {
	public abstract int insertRoomList(ArrayList<RoomVo> roomVoList) throws SQLException;
	public abstract ArrayList<HashMap<String,Object>> selectRoomList(HashMap<String,Object> hashMap) throws SQLException;
	public abstract ArrayList<HashMap<String,Object>> selectDisplayList(HashMap<String,Object> hashMap) throws SQLException;
	public abstract int insertDisplayList(ArrayList<DisplayVo> displayVoList) throws SQLException;
	public abstract ArrayList<HashMap<String,Object>> selectIotGroupList(HashMap<String,Object> hashMap)throws SQLException;
	public abstract int insertIotGroupList(ArrayList<IotGroupVo> iotGroupVoList)throws SQLException;
	public abstract ArrayList<HashMap<String,Object>> selectIotReceiverList(HashMap<String,Object> hashMap)throws SQLException;
	public abstract int insertIotReceiverList(ArrayList<IotReceiverVo> iotReceiverVoList)throws SQLException;
	public abstract ArrayList<HashMap<String,Object>> selectIotControllerList(HashMap<String,Object> hashMap)throws SQLException;
	public abstract int insertIotControllerList(ArrayList<IotControllerVo> iotControllerVoList)throws SQLException;
	public abstract ArrayList<HashMap<String,Object>> selectIotList(HashMap<String,Object> hashMap)throws SQLException;
	
	public ArrayList<HashMap<String,Object>> selectCategoryList(HashMap<String,Object> hashMap) throws SQLException;
	public ArrayList<HashMap<String,Object>> selectOrderList(HashMap<String,Object> hashMap) throws SQLException;
	public ArrayList<HashMap<String,Object>> selectProductList(HashMap<String,Object> hashMap) throws SQLException;
	public int insertProductList(ArrayList<ProductVo> productVoList) throws SQLException;
}
