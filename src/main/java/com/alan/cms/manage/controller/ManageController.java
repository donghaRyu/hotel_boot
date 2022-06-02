package com.alan.cms.manage.controller;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.log.vo.NoticeLogVo;
import com.alan.cms.log.vo.RoomNotiLogVo;
import com.alan.cms.manage.service.ManageServiceImpl;
import com.alan.cms.manage.vo.ManageVo;

@Controller
public class ManageController {

	@Autowired
	ManageServiceImpl manageService;

	private static final Logger logger = LoggerFactory.getLogger(ManageController.class);

	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc 객실 관리 페이지 이동
	 */
	@RequestMapping(value = "/manage/rooms", method = RequestMethod.GET)
	public ModelAndView rooms(HttpServletRequest req, ModelAndView mav, ManageVo manageVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			//mav.addObject("data", manageService.getRoomListTms(req,manageVo));
			mav.addObject("data",manageService.getManageChannelInfo(req,locale));
			mav.setViewName("/manage/roomTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", manageService.getRoomListCms(req,manageVo));
			mav.setViewName("/manage/roomCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}


	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @param manageVo
	 * @return
	 * @throws Exception
	 * @desc 통합관리자 전용 각 회사별 객실관리 정보 ( 객실 관리 채널 입장 )
	 */
	@RequestMapping(value = "/manage/rooms/company", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> roomsCompanyProc(HttpServletRequest req, ModelAndView mav,@RequestBody ManageVo manageVo ) throws Exception{
		return manageService.getRoomListTms(req,manageVo);
	}



	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param companyId
	 * @param clientId
	 * @return
	 * @throws Exception
	 * @desc 객실관리 객실 클릭시 셋탑 프론트 요청및 객실 사용자 정보를 비동기 리턴한다.
	 */
	@RequestMapping(value = "/manage/room/{companyId}/{clientId}", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> modifyRoom(HttpServletRequest req, Locale locale, @PathVariable("companyId") int companyId, @PathVariable("clientId") int clientId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = manageService.getRoomTms(req, locale,(ManageVo)new ManageVo().setCompanyId(companyId).setRoomId(clientId));
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			resultMap = manageService.getRoomCms(req,(ManageVo)new ManageVo().setCompanyId(companyId).setRoomId(clientId), locale);
		}
		return resultMap;
	}


	@RequestMapping(value = "/manage/authExtention", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> authExtention(HttpServletRequest req) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		return resultMap;
	}



	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc 공지사항 관리 페이지 이동
	 */
	@RequestMapping(value = "/manage/notices", method = RequestMethod.GET)
	public ModelAndView notices(HttpServletRequest req, ModelAndView mav, ManageVo manageVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", manageService.getNoticeInfo(req,locale));
			mav.setViewName("/manage/noticeTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", manageService.getRoomListByRoomBuildingCms(req,manageVo, locale));
			mav.setViewName("/manage/noticeCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}





	/**
	 * @author 김태경
	 * @param req
	 * @param manageVo
	 * @return
	 * @throws Exception
	 * @desc
	 */
	@RequestMapping(value = "/manage/notices", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addNoticesProc(HttpServletRequest req,@RequestBody ManageVo manageVo,Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = manageService.getRoomListByRoomBuildingTms(req,manageVo,locale);
		}else {
			resultMap = manageService.getRoomListByRoomBuildingCms(req,manageVo,locale);
		}
		return resultMap;
	}


	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc 공지사항 관리 페이지 이동
	 */
	@RequestMapping(value = "/manage/frontCallLogs", method = RequestMethod.GET)
	public ModelAndView frontCallLogs(HttpServletRequest req, ModelAndView mav, RoomNotiLogVo clientNotiLogVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", manageService.getNoticeLogListTms(req,clientNotiLogVo,locale));
			mav.setViewName("/manage/frontCallLogTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", manageService.getNoticeLogListCms(req,clientNotiLogVo,locale));
			mav.setViewName("/manage/frontCallLogCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 미처리 요청을 조회한다.
	 */
	@RequestMapping(value = "/manage/notice/count", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> noticeCountProc(HttpServletRequest req, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap = manageService.getRoomNotiBeingProcessedListCountCms(req);
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param mav
	 * @param NoticeLogVo
	 * @return
	 * @throws Exception
	 * @desc Notice 로그 페이지 이동
	 */
	@RequestMapping(value = "/manage/noticeLogs", method = RequestMethod.GET)
	public ModelAndView lotLogs(HttpServletRequest req, ModelAndView mav, NoticeLogVo noticeLogVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", manageService.getNoticeLogListTms(req,noticeLogVo,locale));
			mav.setViewName("/manage/noticeLogTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", manageService.getNoticeLogListCms(req,noticeLogVo,locale));
			mav.setViewName("/manage/noticeLogCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param companyId
	 * @param noticeType
	 * @return
	 * @throws Exception
	 * @desc 가맹점별, 공지 타입별 공지사항 리스트 조회 Ajax
	 */
	@RequestMapping(value = "/manage/notice/{companyId}/{noticeType}", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> getNoticeListBefore(HttpServletRequest req, Locale locale, @PathVariable("companyId") int companyId, @PathVariable("noticeType") String noticeType) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = manageService.getNoticeLogListBeforeTms(req, (NoticeLogVo)new NoticeLogVo().setCompanyId(companyId).setNoticeType(noticeType), locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			resultMap = manageService.getNoticeLogListBeforeCms(req,(NoticeLogVo)new NoticeLogVo().setCompanyId(companyId).setNoticeType(noticeType), locale);
		}
		return resultMap;
	}

}