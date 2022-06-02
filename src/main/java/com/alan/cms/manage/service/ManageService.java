package com.alan.cms.manage.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.log.vo.NoticeLogVo;
import com.alan.cms.log.vo.RoomNotiLogVo;
import com.alan.cms.manage.vo.ManageVo;

public interface ManageService {
	public abstract HashMap<String,Object> getRoomListTms(HttpServletRequest req, ManageVo manageVo) throws Exception;
	public abstract HashMap<String,Object> getRoomListCms(HttpServletRequest req, ManageVo manageVo) throws Exception;
	public abstract HashMap<String,Object> getRoomListByRoomBuildingTms(HttpServletRequest req, ManageVo manageVo,Locale locale) throws Exception;
	public abstract HashMap<String,Object> getRoomListByRoomBuildingCms(HttpServletRequest req, ManageVo manageVo,Locale locale) throws Exception;
	public abstract HashMap<String,Object> getRoomTms(HttpServletRequest req, Locale locale, ManageVo manageVo) throws Exception;
	public abstract HashMap<String,Object> getRoomCms(HttpServletRequest req, ManageVo manageVo, Locale locale) throws Exception;
//	public abstract HashMap<String,Object> updateRoomUserInfo(ManageVo manageVo)throws Exception;
	public abstract HashMap<String,Object> getNoticeLogListCms(HttpServletRequest req, RoomNotiLogVo roomNotiLogVo, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getNoticeLogListTms(HttpServletRequest req, RoomNotiLogVo roomNotiLogVo, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getRoomNotiBeingProcessedListCountCms(HttpServletRequest req)throws Exception;
	public abstract HashMap<String,Object> getManageChannelInfo(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getNoticeInfo(HttpServletRequest req, Locale locale)throws Exception;
	public abstract HashMap<String,Object> getNoticeLogListTms(HttpServletRequest req, NoticeLogVo noticeLogVo,Locale locale)throws Exception;
	public abstract HashMap<String,Object> getNoticeLogListCms(HttpServletRequest req, NoticeLogVo noticeLogVo,Locale locale)throws Exception;
	public abstract HashMap<String,Object> getNoticeLogListBeforeTms(HttpServletRequest req, NoticeLogVo noticeLogVo,Locale locale)throws Exception;
	public abstract HashMap<String,Object> getNoticeLogListBeforeCms(HttpServletRequest req, NoticeLogVo noticeLogVo,Locale locale)throws Exception;

}
