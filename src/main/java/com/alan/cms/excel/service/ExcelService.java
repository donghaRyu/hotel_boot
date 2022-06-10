package com.alan.cms.excel.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.iot.vo.IotControllerVo;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotReceiverVo;
import com.alan.cms.room.vo.RoomVo;

public interface ExcelService {
	public abstract void downloadExcelFileDataTms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadExcelFileDataCms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadExcelFileData(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract HashMap<String,Object> uploadRoomExcelFileDataTms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> uploadRoomExcelFileDataCms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract void downloadRoomSampleExcelFileTms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadRoomSampleExcelFileCms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadDisplaySampleExcelFileTms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadDisplaySampleExcelFileCms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadIotGroupSampleExcelFileTms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadIotGroupSampleExcelFileCms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadIotReceiverSampleExcelFileTms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadIotReceiverSampleExcelFileCms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadIotControllerSampleExcelFileTms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public abstract void downloadIotControllerSampleExcelFileCms(HttpServletRequest request, HttpServletResponse response,Locale locale) throws Exception;
	public void downloadProductSampleExcelFile(HttpServletRequest request,HttpServletResponse response, Locale locale) throws Exception;
	public abstract HashMap<String,Object> checkRoomDefendancy(HttpServletRequest request, RoomVo roomVo,Locale locale) throws Exception;
	public abstract HashMap<String,Object> checkDisplayDefendancy(HttpServletRequest req, DisplayVo displayVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> checkIotGroupDefendency(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> checkIotReceiverDefendency(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> checkIotControllerDefendency(HttpServletRequest req, IotControllerVo iotControllerVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> uploadDisplayExcelFileDataTms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> uploadDisplayExcelFileDataCms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> uploadIotGroupExcelFileDataTms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> uploadIotGroupExcelFileDataCms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> uploadIotControllerExcelFileDataTms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> uploadIotControllerExcelFileDataCms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> uploadIotReceiverExcelFileDataTms(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> uploadIotReceiverExcelFileDataCms(HttpServletRequest req, Locale locale)throws Exception;
	public HashMap<String,Object> uploadProductExcelFileData(HttpServletRequest req, AccountVo accountVo, Locale locale)throws Exception;


}
