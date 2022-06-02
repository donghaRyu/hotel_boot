package com.alan.cms.iot.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.iot.vo.IotControllerVo;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotReceiverVo;
import com.alan.cms.iot.vo.IotTypeAttrVo;
import com.alan.cms.iot.vo.IotTypeVo;
import com.alan.cms.iot.vo.IotVo;
public interface IotDao {

	/*IotController-START*/
	public abstract ArrayList<IotControllerVo> selectIotControllerList(IotControllerVo iotControllerVo)throws SQLException;
	public abstract ArrayList<IotControllerVo> selectIotControllerByCompanyIdAndRoomId(IotControllerVo iotControllerVo)throws SQLException;
	public abstract ArrayList<IotControllerVo> selectIotControllerByMacAndPosition(IotControllerVo iotControllerVo)throws SQLException;
	public abstract ArrayList<IotControllerVo> selectIotControllerByMacAddress(IotControllerVo iotControllerVo)throws SQLException;

	public abstract IotControllerVo selectIotControllerById(IotControllerVo iotControllerVo)throws SQLException;
	public abstract ArrayList<IotControllerVo> selectIotControllerIdListById(ArrayList<IotControllerVo> iotControllerVoList)throws SQLException;
	public abstract int selectIotControllerListCount(IotControllerVo iotControllerVo)throws SQLException;

	public abstract int insertIotController(IotControllerVo iotControllerVo)throws SQLException;
	public abstract int updateIotController(IotControllerVo iotControllerVo)throws SQLException;
	public abstract int updateIotControllerList(ArrayList<IotControllerVo> iotControllerVoList)throws SQLException;

	public abstract int deleteIotController(IotControllerVo iotControllerVo)throws SQLException;
	public abstract int deleteIotControllerList(ArrayList<IotControllerVo> iotControllerVoList)throws SQLException;

	/*IotController-END*/

	/*IotReceiver-START*/
	public abstract ArrayList<IotReceiverVo> selectIotReceiverList(IotReceiverVo iotReceiverVo)throws SQLException;
	public abstract ArrayList<IotReceiverVo> selectIotReceiverByCompanyIdAndRoomId(IotReceiverVo iotReceiverVo)throws SQLException;
	public abstract ArrayList<IotReceiverVo> selectIotReceiverByMacAndPosition(IotReceiverVo iotReceiverVo)throws SQLException;
	public abstract ArrayList<IotReceiverVo> selectIotReceiverByMacAddress(IotReceiverVo iotReceiverVo)throws SQLException;

	public abstract IotReceiverVo selectIotReceiverById(IotReceiverVo iotReceiverVo)throws SQLException;
	public abstract ArrayList<IotReceiverVo> selectIotReceiverIdListById(ArrayList<IotReceiverVo> iotReceiverVoList)throws SQLException;
	public abstract int selectIotReceiverListCount(IotReceiverVo iotReceiverVo)throws SQLException;

	public abstract int insertIotReceiver(IotReceiverVo iotReceiverVo)throws SQLException;
	public abstract int updateIotReceiver(IotReceiverVo iotReceiverVo)throws SQLException;
	public abstract int updateIotReceiverList(ArrayList<IotReceiverVo> iotReceiverVoList)throws SQLException;

	public abstract int deleteIotReceiver(IotReceiverVo iotReceiverVo)throws SQLException;
	public abstract int deleteIotReceiverList(ArrayList<IotReceiverVo> iotReceiverVoList)throws SQLException;
	/*IotReceiver-END*/

	/*IotGroup-START*/
	public abstract ArrayList<IotGroupVo> selectIotGroupList(IotGroupVo iotGroupVo)throws SQLException;
	public abstract ArrayList<IotGroupVo> selectIotGroupListByCompanyId(IotGroupVo iotGroupVo)throws SQLException;
	public abstract IotGroupVo selectIotGroupById(IotGroupVo iotGroupVo)throws SQLException;
	public abstract ArrayList<IotGroupVo> selectIotGroupByCode(IotGroupVo iotGroupVo)throws SQLException;
	public abstract ArrayList<IotGroupVo> selectIotGroupByCodeList(ArrayList<IotGroupVo> iotGroupVoList)throws SQLException;
	public abstract int selectIotGroupListCount(IotGroupVo iotGroupVo)throws SQLException;

	public abstract ArrayList<IotGroupVo> selectIotGroupIdListById(ArrayList<IotGroupVo> iotGroupVoList)throws SQLException;

	public abstract int insertIotGroup(IotGroupVo iotGroupVo)throws SQLException;
	public abstract int updateIotGroup(IotGroupVo iotGroupVo)throws SQLException;

	public abstract int deleteIotGroup(IotGroupVo iotGroupVo)throws SQLException;
	public abstract int deleteIotGroupList(ArrayList<IotGroupVo> iotGroupVo)throws SQLException;
	/*IotGroup-END*/

	/*IotTypeAttr-START*/
	public abstract ArrayList<IotTypeAttrVo> selectIotTypeAttrList(IotTypeAttrVo iotTypeAttrVo)throws SQLException;
	public abstract int selectIotTypeAttrListCount(IotTypeAttrVo iotTypeAttrVo)throws SQLException;
	public abstract IotTypeAttrVo selectIotTypeAttrByIdAndCode(IotTypeAttrVo iotTypeAttrVo)throws SQLException;

	public abstract int insertIotTypeAttr(IotTypeAttrVo iotTypeAttrVo)throws SQLException;
	public abstract int updateIotTypeAttr(IotTypeAttrVo iotTypeAttrVo)throws SQLException;

	public abstract int deleteIotTypeAttr(IotTypeAttrVo iotTypeAttrVo)throws SQLException;
	/*IotTypeAttr-END*/

	/*IotType-START*/
	public abstract ArrayList<IotTypeVo> selectIotTypeList(IotTypeVo iotTypeVo)throws SQLException;
	public abstract ArrayList<IotTypeVo> selectIotTypeByAttrId(IotTypeVo iotTypeVo)throws SQLException;
	public abstract int selectIotTypeListCount(IotTypeVo iotTypeVo)throws SQLException;
	public abstract IotTypeVo selectIotTypeByIdAndCode(IotTypeVo iotTypeVo)throws SQLException;

	public abstract int insertIotType(IotTypeVo iotTypeVo)throws SQLException;
	public abstract int updateIotType(IotTypeVo iotTypeVo)throws SQLException;

	public abstract int deleteIotType(IotTypeVo iotTypeVo)throws SQLException;
	public abstract int deleteIotTypeList(ArrayList<IotTypeVo> iotTypeVoList)throws SQLException;
	/*IotType-END*/

	/*Iot-START*/
	public abstract ArrayList<IotVo> selectIotList(IotVo iotVo)throws SQLException;
	public abstract IotVo selectIotById(IotVo iotVo)throws SQLException;
	public abstract IotVo selectIotByControllerAndReceiver(IotVo iotVo)throws SQLException;
	public abstract int selectIotListCount(IotVo iotVo)throws SQLException;

	public abstract ArrayList<IotVo> selectIotByTypeId(IotVo iotVo)throws SQLException;
	public abstract ArrayList<IotVo> selectIotByGroupId(IotVo iotVo)throws SQLException;
	public abstract ArrayList<IotVo> selectIotByGroupIdList(ArrayList<IotVo> iotVoList)throws SQLException;
	public abstract ArrayList<IotVo> selectIotByControllerId(IotVo iotVo)throws SQLException;
	public abstract ArrayList<IotVo> selectIotByControllerIdList(ArrayList<IotVo> iotVoList)throws SQLException;
	public abstract ArrayList<IotVo> selectIotByReceiverIdList(ArrayList<IotVo> iotVoList)throws SQLException;
	public abstract ArrayList<IotVo> selectIotByReceiverId(IotVo iotVo)throws SQLException;
	public abstract ArrayList<IotVo> selectIotListByRoomId(IotVo iotVo)throws SQLException;


	public abstract int insertIot(IotVo iotVo)throws SQLException;
	public abstract int updateIot(IotVo iotVo)throws SQLException;
	public abstract int updateIotListById(ArrayList<IotVo> iotVoList)throws SQLException;

	public abstract int deleteIot(IotVo iotVo)throws SQLException;
	public abstract int deleteIotList(ArrayList<IotVo> iotVoList)throws SQLException;

}
