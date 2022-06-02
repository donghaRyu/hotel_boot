package com.alan.cms.room.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.room.vo.RoomVo;

public interface RoomService {
	public abstract HashMap<String,Object> getRoomListTms(HttpServletRequest req, RoomVo roomVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getRoomListCms(HttpServletRequest req, RoomVo roomVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getRoomTms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getRoomTms(HttpServletRequest req, Locale locale, RoomVo roomVo) throws Exception;

	public abstract HashMap<String,Object> getRoomCms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getRoomCms(HttpServletRequest req, RoomVo roomVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addRoomTms(HttpServletRequest req, Locale locale, RoomVo roomVo)throws Exception;
	public abstract HashMap<String,Object> addRoomCms(HttpServletRequest req, Locale locale, RoomVo roomVo)throws Exception;

	public abstract HashMap<String,Object> updateRoomTms(HttpServletRequest req, Locale locale, RoomVo roomVo)throws Exception;
	public abstract HashMap<String,Object> updateRoomCms(HttpServletRequest req, RoomVo roomVo, Locale locale)throws Exception;

	public abstract HashMap<String,Object> removeRoomTms(HttpServletRequest req, Locale locale, RoomVo roomVo)throws Exception;
	public abstract HashMap<String,Object> removeRoomCms(HttpServletRequest req, RoomVo roomVo, Locale locale)throws Exception;

	public abstract HashMap<String,Object> removeRoomListTms(HttpServletRequest req, Locale locale, ArrayList<RoomVo> roomVoList)throws Exception;
	public abstract HashMap<String,Object> removeRoomListCms(HttpServletRequest req, Locale locale, ArrayList<RoomVo> roomVoList)throws Exception;

	public abstract HashMap<String,Object> getRoomPostionInfoByCompanyIdTms(HttpServletRequest req, Locale locale, RoomVo roomVo)throws Exception;
	public abstract HashMap<String,Object> getRoomPostionInfoByCompanyIdCms(HttpServletRequest req, Locale locale)throws Exception;

	public abstract HashMap<String,Object> getRoomListByCompanyId(HttpServletRequest req, Locale locale, int companyId)throws Exception;
	public abstract HashMap<String,Object> getRoomListByCompanyId(HttpServletRequest req, Locale locale)throws Exception;

	public abstract ArrayList<RoomVo> getRoomListAll() throws Exception;
}
