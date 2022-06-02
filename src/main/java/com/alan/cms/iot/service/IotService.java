package com.alan.cms.iot.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.iot.vo.IotControllerVo;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotReceiverVo;
import com.alan.cms.iot.vo.IotTypeAttrVo;
import com.alan.cms.iot.vo.IotTypeVo;
import com.alan.cms.iot.vo.IotVo;
import com.alan.cms.log.vo.IotLogVo;


public interface IotService {

	public abstract HashMap<String,Object> getRoomByCompanyId(HttpServletRequest req, Locale locale, int companyId) throws Exception;
	public abstract HashMap<String,Object> getIotInfoByRoomIdTms(HttpServletRequest req, Locale locale, int companyId, int roomId) throws Exception;
	public abstract HashMap<String,Object> getIotInfoByRoomIdCms(HttpServletRequest req, Locale locale, int companyId, int roomId) throws Exception;

	/*Iot-START*/
	public abstract HashMap<String,Object> getIotListTms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotListCms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getIotWriteTms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotWriteTms(HttpServletRequest req, int iotId, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotWriteCms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotWriteCms(HttpServletRequest req, int iotId, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addIotTms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addIotCms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> updateIotTms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateIotCms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeIotTms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotCms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeIotListTms(HttpServletRequest req, ArrayList<IotVo> iotVoList, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotListCms(HttpServletRequest req, ArrayList<IotVo> iotVoList, Locale locale) throws Exception;
	/*Iot-END*/

	/*IotController-START*/
	public abstract HashMap<String,Object> getIotControllerListTms(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotControllerListCms(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getIotControllerWriteTms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotControllerWriteTms(HttpServletRequest req, int iotControllerId, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotControllerWriteCms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotControllerWriteCms(HttpServletRequest req, int iotControllerId, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addIotControllerTms(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addIotControllerCms(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> updateIotControllerTms(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateIotControllerCms(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeIotControllerTms(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotControllerCms(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeIotControllerListTms(HttpServletRequest req, ArrayList<IotControllerVo> iotControllerVoList, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotControllerListCms(HttpServletRequest req, ArrayList<IotControllerVo> iotControllerVoList, Locale locale) throws Exception;
	/*IotController-END*/

	/*IotReceiver-START*/
	public abstract HashMap<String,Object> getIotReceiverListTms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotReceiverListCms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getIotReceiverWriteTms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotReceiverWriteTms(HttpServletRequest req, int iotReceiverId, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotReceiverWriteCms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotReceiverWriteCms(HttpServletRequest req, int iotReceiverId, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addIotReceiverTms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addIotReceiverCms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> updateIotReceiverTms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateIotReceiverCms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeIotReceiverTms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotReceiverCms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeIotReceiverListTms(HttpServletRequest req, ArrayList<IotReceiverVo> iotReceiverVoList, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotReceiverListCms(HttpServletRequest req, ArrayList<IotReceiverVo> iotReceiverVoList, Locale locale) throws Exception;
	/*IotReceiver-END*/

	/*IotGroup-START*/
	public abstract HashMap<String,Object> getIotGroupListTms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotGroupListCms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotGroupById(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getIotGroupWriteTms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotGroupWriteTms(HttpServletRequest req, int iotGroupId, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotGroupWriteCms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotGroupWriteCms(HttpServletRequest req, int iotGroupId, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addIotGroupTms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addIotGroupCms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> updateIotGroupTms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateIotGroupCms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeIotGroupTms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotGroupCms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeIotGroupListTms(HttpServletRequest req, ArrayList<IotGroupVo> iotGroupVoList, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotGroupListCms(HttpServletRequest req, ArrayList<IotGroupVo> iotGroupVoList, Locale locale) throws Exception;
	/*IotGroup-END*/

	/*IotTypeAttr-START*/
	public abstract HashMap<String,Object> getIotTypeAttrList(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getIotTypeAttrListById(HttpServletRequest req, IotTypeVo iotTypeVo,Locale locale) throws Exception;

	public abstract HashMap<String,Object> addIotTypeAttr(HttpServletRequest req, IotTypeAttrVo iotTypeAttrVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateIotTypeAttr(HttpServletRequest req, IotTypeAttrVo iotTypeAttrVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotTypeAttr(HttpServletRequest req, IotTypeAttrVo iotTypeAttrVo, Locale locale) throws Exception;
	/*IotTypeAttr-END*/

	/*IotType-START*/
	public abstract HashMap<String,Object> addIotType(HttpServletRequest req, IotTypeVo iotTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateIotType(HttpServletRequest req, IotTypeVo iotTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeIotType(HttpServletRequest req, IotTypeVo iotTypeVo, Locale locale) throws Exception;
	/*IotType-END*/

	/*IotLog-START*/
	public abstract HashMap<String, Object> getIotLogListTms(HttpServletRequest req, IotLogVo iotLogVo, Locale locale) throws Exception;
	public abstract HashMap<String, Object> getIotLogListCms(HttpServletRequest req, IotLogVo iotLogVo, Locale locale) throws Exception;
	/*IotLog-END*/
}
