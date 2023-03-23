package com.alan.cms.room.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.room.service.RoomServiceImpl;
import com.alan.cms.room.vo.RoomVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="방", description="방 관련 api")
@Controller
public class RoomController {

	private static final Logger logger = LoggerFactory.getLogger(RoomController.class);


	@Autowired
	RoomServiceImpl roomService;

	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc 객실 리스트 페이지로 이동 TMS,CMS  (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "방 리스트 조회", 
			description = "방 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/rooms", method = RequestMethod.GET)
	public ModelAndView rooms(HttpServletRequest req, ModelAndView mav, RoomVo roomVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", roomService.getRoomListTms(req, roomVo,locale));
			mav.setViewName("/room/roomTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", roomService.getRoomListCms(req, roomVo, locale));
			mav.setViewName("/room/roomCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param layoutVo
	 * @return
	 * @throws Exception
	 * @desc 객실 등록 페이지로 이동 TMS,CMS  (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "객실 등록 페이지로 이동", 
			description = "객실 등록 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/room", method = RequestMethod.GET)
	public ModelAndView addRoom(HttpServletRequest req, ModelAndView mav, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", roomService.getRoomTms(req, locale));
			mav.setViewName("/room/roomModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", roomService.getRoomCms(req, locale));
			mav.setViewName("/room/roomModifyCms");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param layoutVo
	 * @return
	 * @throws Exception
	 * @desc 객실 수정  페이지로 이동 TMS,CMS  (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "객실 수정 페이지로 이동", 
			description = "객실 수정 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@Parameter(description="리소스 아이디", required=true)
	@RequestMapping(value = "/room/{roomId}", method = RequestMethod.GET)
	public ModelAndView modifyRoom(HttpServletRequest req, Locale locale, ModelAndView mav, @PathVariable int roomId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			HashMap<String,Object> resultMap = roomService.getRoomTms(req, locale, new RoomVo().setRoomId(roomId));
			if(resultMap.get("result").equals(Constant.XHR_REQUEST_FAIL)) {
				mav.setViewName("/error/404");
				return mav;
			}
			mav.addObject("data", resultMap);
			mav.setViewName("/room/roomModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			HashMap<String,Object> resultMap = roomService.getRoomCms(req, new RoomVo().setRoomId(roomId), locale);
			if(resultMap.get("result").equals(Constant.XHR_REQUEST_FAIL)) {
				mav.setViewName("/error/404");
				return mav;
			}
			mav.addObject("data", resultMap);
			mav.setViewName("/room/roomModifyCms");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param roomVo
	 * @return
	 * @throws Exception
	 * @desc 특정회사에 대한 공간 선택 정보를 가져온다. (통합관리자)
	 */
	@Operation(summary = "특정회사에 대한 공간 선택 정보 조회(통합관리자)", 
			description = "특정회사에 대한 공간 선택 정보를 가져온다.(통합관리자)")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/room/position", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> roomPositionProc(HttpServletRequest req, Locale locale,
			@Parameter(description="RoomVo 객체", required=true)@RequestBody RoomVo roomVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return roomService.getRoomPostionInfoByCompanyIdTms(req, locale, roomVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return roomService.getRoomPostionInfoByCompanyIdCms(req, locale);
		}else {
			HashMap<String,Object> resultMap =  new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}



	/**
	 *@author 김태경
	 * @param req
	 * @param locale
	 * @param roomVo
	 * @return
	 * @throws Exception
	 * @desc 객실 정보를 등록 한다.(통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "방 정보 등록(통합관리자, 가맹점 관리자)", 
			description = "방 정보를 등록한다.(통합관리자, 가맹점 관리자)")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/room", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addRoomProc(HttpServletRequest req, Locale locale,
			@Parameter(description="RoomVo 객체", required=true)@RequestBody RoomVo roomVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return roomService.addRoomTms(req, locale, roomVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return roomService.addRoomCms(req, locale, roomVo);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param roomVo
	 * @return
	 * @throws Exception
	 * @desc 객실 정보를 수정한다. (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "방 정보 수정(통합관리자, 가맹점 관리자)", 
			description = "방 정보를 수정한다.(통합관리자, 가맹점 관리자)")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/room", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyRoomProc(HttpServletRequest req, Locale locale,
			@Parameter(description="RoomVo 객체", required=true)@RequestBody RoomVo roomVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return roomService.updateRoomTms(req, locale, roomVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return roomService.updateRoomCms(req, roomVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param roomVo
	 * @return
	 * @throws Exception
	 * @desc 객실 정보 1건을 물리 삭제한다. (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "방 정보 단건 삭제(통합관리자, 가맹점 관리자)", 
			description = "단건 방 정보를 삭제한다.(통합관리자, 가맹점 관리자)")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/room", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeRoomProc(HttpServletRequest req, Locale locale,
			@Parameter(description="RoomVo 객체", required=true)@RequestBody RoomVo roomVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return roomService.removeRoomTms(req, locale, roomVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return roomService.removeRoomCms(req, roomVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param roomVoList
	 * @return
	 * @throws Exception
	 * @desc 객실 여러건을 일괄 삭제한다. (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "방 정보 다건 삭제(통합관리자, 가맹점 관리자)", 
			description = "다건 방 정보를 삭제한다.(통합관리자, 가맹점 관리자)")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/rooms", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String, Object> removeRoomsProc (HttpServletRequest req, Locale locale, 
			@Parameter(description="RoomVo List 객체", required=true)@RequestBody ArrayList<RoomVo> roomVoList) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return roomService.removeRoomListTms(req, locale, roomVoList);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return roomService.removeRoomListCms(req, locale, roomVoList);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param companyId
	 * @return
	 * @throws Exception
	 * @desc 가맹점 아이디에 따른 룸리스트를 가져온다.
	 */
	@Operation(summary = "업체 아이디에 따른 방 리스트 조회", 
			description = "업체 아이디에 따른 방 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/room/company/{companyId}", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String, Object> getRoomListByCompanyId (HttpServletRequest req, Locale locale, 
			@Parameter(description="업체 아이디", required=true)@PathVariable int companyId) throws Exception{
		return roomService.getRoomListByCompanyId(req, locale, companyId);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param companyId
	 * @return
	 * @throws Exception
	 * @desc 룸리스트를 가져온다.
	 */
	@Operation(summary = "방 리스트 조회", 
			description = "방 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/room/company", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String, Object> getRoomListByCompanyId (HttpServletRequest req, Locale locale) throws Exception{
		return roomService.getRoomListByCompanyId(req, locale);
	}


	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param roomVoList
	 * @return
	 * @throws Exception
	 * @desc 기기 들에게 redis 푸시를 날린다. (통합관리자, 가맹점 관리자)
	 */
//	@ResponseBody
//	@RequestMapping(value = "/rooms/push", method = RequestMethod.POST)
//	public HashMap<String,Object> pushRoomsProc(HttpServletRequest req, Locale locale, @RequestBody ArrayList<RoomVo> roomVoList) throws Exception{
//		AccountVo accountVo = (AccountVo)req.getAttribute("user");
//		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
//			JsonObject jsonObject = new JsonObject();
//
//			String ko ="";
//			String us ="";
//			String cn ="";
//			String jp ="";
//
//			if(roomVoList.size() > 0) {
//				ko = !StringUtils.isEmpty(roomVoList.get(0).getMessageKo()) ? roomVoList.get(0).getMessageKo() : "";
//				us = !StringUtils.isEmpty(roomVoList.get(0).getMessageUs()) ? roomVoList.get(0).getMessageUs() : "";
//				cn = !StringUtils.isEmpty(roomVoList.get(0).getMessageCn()) ? roomVoList.get(0).getMessageCn() : "";
//				jp = !StringUtils.isEmpty(roomVoList.get(0).getMessageJp()) ? roomVoList.get(0).getMessageJp() : "";
//			}
//
//			jsonObject.addProperty("ko", ko);
//			jsonObject.addProperty("us", us);
//			jsonObject.addProperty("cn", cn);
//			jsonObject.addProperty("jp", jp);
//
//			return roomService.pushToRoomListTms(req, locale, roomVoList, jsonObject);
//		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
//			JsonObject jsonObject = new JsonObject();
//
//			String ko ="";
//			String us ="";
//			String cn ="";
//			String jp ="";
//
//			if(roomVoList.size() > 0) {
//				ko = !StringUtils.isEmpty(roomVoList.get(0).getMessageKo()) ? roomVoList.get(0).getMessageKo() : "";
//				us = !StringUtils.isEmpty(roomVoList.get(0).getMessageUs()) ? roomVoList.get(0).getMessageUs() : "";
//				cn = !StringUtils.isEmpty(roomVoList.get(0).getMessageCn()) ? roomVoList.get(0).getMessageCn() : "";
//				jp = !StringUtils.isEmpty(roomVoList.get(0).getMessageJp()) ? roomVoList.get(0).getMessageJp() : "";
//			}
//
//			jsonObject.addProperty("ko", ko);
//			jsonObject.addProperty("us", us);
//			jsonObject.addProperty("cn", cn);
//			jsonObject.addProperty("jp", jp);
//			return roomService.pushToRoomListCms(req, locale, roomVoList, jsonObject);
//		}else {
//			HashMap<String,Object> resultMap = new HashMap<String,Object>();
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			return resultMap;
//		}
//	}
	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param roomVoList
	 * @return
	 * @throws Exception
	 * @desc 기기 하나에게 redis 푸시를 날린다.
	 */
//	@ResponseBody
//	@RequestMapping(value = "/room/push", method = RequestMethod.POST)
//	public HashMap<String,Object> pushRoomsProc(HttpServletRequest req, Locale locale, @RequestBody RoomVo roomVo) throws Exception{
//		JsonObject jsonObject = new JsonObject();
//		String ko ="";
//		String us ="";
//		String cn ="";
//		String jp ="";
//
//		ko = !StringUtils.isEmpty(roomVo.getMessageKo()) ? roomVo.getMessageKo() : "";
//		us = !StringUtils.isEmpty(roomVo.getMessageUs()) ? roomVo.getMessageUs() : "";
//		cn = !StringUtils.isEmpty(roomVo.getMessageCn()) ? roomVo.getMessageCn() : "";
//		jp = !StringUtils.isEmpty(roomVo.getMessageJp()) ? roomVo.getMessageJp() : "";
//
//		jsonObject.addProperty("ko", ko);
//		jsonObject.addProperty("us", us);
//		jsonObject.addProperty("cn", cn);
//		jsonObject.addProperty("jp", jp);
//		return roomService.pushToRoom(req, locale, roomVo, jsonObject);
//	}


	//커밋 테스트
}
