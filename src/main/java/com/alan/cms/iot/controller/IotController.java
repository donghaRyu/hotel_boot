package com.alan.cms.iot.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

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
import com.alan.cms.iot.service.IotServiceImpl;
import com.alan.cms.iot.vo.IotControllerVo;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotReceiverVo;
import com.alan.cms.iot.vo.IotTypeAttrVo;
import com.alan.cms.iot.vo.IotTypeVo;
import com.alan.cms.iot.vo.IotVo;
import com.alan.cms.log.vo.IotLogVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="IoT", description="IoT 관련 api")
@Controller
public class IotController {

	@Autowired
	IotServiceImpl iotService;



	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotControllerVo
	 * @return
	 * @throws Exception
	 * @desc IOT Controller List 페이지로 이동
	 */
	@Operation(summary = "IoT Controller 리스트 조회", 
			description = "IoT Controller 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/controllers", method = RequestMethod.GET)
	public ModelAndView iotControllerList(HttpServletRequest req, Locale locale, ModelAndView mav, IotControllerVo iotControllerVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotControllerListTms(req,iotControllerVo,locale));
			mav.setViewName("/iot/iotControllerTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotControllerListCms(req,iotControllerVo,locale));
			mav.setViewName("/iot/iotControllerCms");
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotControllerVo
	 * @return
	 * @throws Exception
	 * @desc IOT Controller 등록 페이지로 이동
	 */
	@Operation(summary = "IoT Controller 등록 페이지", 
			description = "IoT Controller 등록 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/controller", method = RequestMethod.GET)
	public ModelAndView addIotController(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotControllerWriteTms(req,locale));
			mav.setViewName("/iot/iotControllerWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotControllerWriteCms(req,locale));
			mav.setViewName("/iot/iotControllerWriteCms");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotControllerId
	 * @return
	 * @throws Exception
 	 * @desc IOT Controller 수정 페이지로 이동
	 */
	@Operation(summary = "IoT Controller 수정 페이지", 
			description = "IoT Controller 수정 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/controller/{iotControllerId}", method = RequestMethod.GET)
	public ModelAndView modifyIotController(HttpServletRequest req, Locale locale, ModelAndView mav, @PathVariable int iotControllerId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotControllerWriteTms(req,iotControllerId,locale));
			mav.setViewName("/iot/iotControllerWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotControllerWriteCms(req,iotControllerId,locale));
			mav.setViewName("/iot/iotControllerWriteCms");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param companyId
	 * @return
	 * @desc 가맹점 선택시 roomList 조회 Ajax
	 * @throws Exception
	 */
	@Operation(summary = "방 리스트 조회", 
			description = "Ajax 요청으로 방 정보를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/roomAndThemeInfo/{companyId}" ,method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> getRoomAndThemeByCompanyId(HttpServletRequest req, Locale locale, 
			@Parameter(description="업체 아이디", in=ParameterIn.PATH, required=true)@PathVariable int companyId) throws Exception{
		return iotService.getRoomByCompanyId(req,locale,companyId);
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param companyId
	 * @return
	 * @desc 가맹점 선택시 GroupList,Controller List, Receiver List 조회 Ajax
	 * @throws Exception
	 */
	@Operation(summary = "GroupList,Controller List, Receiver List 조회", 
			description = "가맹점 선택시 Ajax 요청으로 GroupList,Controller List, Receiver List 정보를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/{companyId}/{roomId}" , method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> getIotInfoByCompanyId(HttpServletRequest req, Locale locale, 
			@Parameter(description="업체 아이디", in=ParameterIn.PATH, required=true)@PathVariable int companyId, 
			@Parameter(description="방 아이디", in=ParameterIn.PATH, required=true)@PathVariable int roomId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.getIotInfoByRoomIdTms(req,locale,companyId,roomId);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			return iotService.getIotInfoByRoomIdCms(req,locale,companyId,roomId);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotControllerVo
	 * @return
	 * @throws Exception
	 * @desc Controller 등록 Ajax
	 */
	@Operation(summary = "IoT Controller 등록", 
			description = "IoT Controller를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/controller", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addIotController(HttpServletRequest req, Locale locale, 
			@Parameter(description="IoTControllerVo 객체", required=true)@RequestBody IotControllerVo iotControllerVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.addIotControllerTms(req, iotControllerVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.addIotControllerCms(req, iotControllerVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotControllerVo
	 * @return
	 * @throws Exception
	 * @desc Controller 수정 Ajax
	 */
	@Operation(summary = "IoT Controller 수정", 
			description = "IoT Controller를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/iot/controller", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateIotController(HttpServletRequest req, Locale locale, 
			@Parameter(description="IoTControllerVo 객체", required=true)@RequestBody IotControllerVo iotControllerVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.updateIotControllerTms(req, iotControllerVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.updateIotControllerCms(req, iotControllerVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotControllerVo
	 * @return
	 * @throws Exception
	 * @desc 1건 삭제
	 */
	@Operation(summary = "IoT Controller 단건 삭제", 
			description = "단건 IoT Controller를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/iot/controller", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotController(HttpServletRequest req, Locale locale, 
			@Parameter(description="IoTControllerVo 객체", required=true)@RequestBody IotControllerVo iotControllerVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotControllerTms(req, iotControllerVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.removeIotControllerCms(req, iotControllerVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotControllerVoList
	 * @return
	 * @throws Exception
	 * @desc 다건 삭제
	 */
	@Operation(summary = "IoT Controller 다건 삭제", 
			description = "다건 IoT Controller를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/controllers", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotControllerList(HttpServletRequest req, Locale locale, 
			@Parameter(description="IoTControllerVo List 객체", required=true)@RequestBody ArrayList<IotControllerVo> iotControllerVoList) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotControllerListTms(req, iotControllerVoList, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.removeIotControllerListCms(req, iotControllerVoList, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotReceiverVo
	 * @return
	 * @throws Exception
	 * @desc Receiver 리스트 페이지로 이동
	 */
	@Operation(summary = "IoT Receiver 리스트 조회", 
			description = "IoT Receiver 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/receivers", method = RequestMethod.GET)
	public ModelAndView iotReceiverList(HttpServletRequest req, Locale locale, ModelAndView mav, IotReceiverVo iotReceiverVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotReceiverListTms(req,iotReceiverVo,locale));
			mav.setViewName("/iot/iotReceiverTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotReceiverListCms(req,iotReceiverVo,locale));
			mav.setViewName("/iot/iotReceiverCms");
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotReceiverVo
	 * @return
	 * @throws Exception
	 * @desc IOT Recevier 등록 페이지로 이동
	 */
	@Operation(summary = "IoT Receiver 등록 페이지", 
			description = "IoT Receiver 등록 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/receiver", method = RequestMethod.GET)
	public ModelAndView addIotReceiver(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotReceiverWriteTms(req,locale));
			mav.setViewName("/iot/iotReceiverWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotReceiverWriteCms(req,locale));
			mav.setViewName("/iot/iotReceiverWriteCms");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotReceiverId
	 * @return
	 * @throws Exception
 	 * @desc IOT Receiver 수정 페이지로 이동
	 */
	@Operation(summary = "IoT Receiver 수정 페이지", 
			description = "IoT Receiver 수정 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/receiver/{iotReceiverId}", method = RequestMethod.GET)
	public ModelAndView modifyIotReceiver(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="iotReceiver 아이디", required=true)@PathVariable int iotReceiverId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotReceiverWriteTms(req,iotReceiverId,locale));
			mav.setViewName("/iot/iotReceiverWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotReceiverWriteCms(req,iotReceiverId,locale));
			mav.setViewName("/iot/iotReceiverWriteCms");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotReceiverVo
	 * @return
	 * @throws Exception
	 * @desc Receiver 등록 Ajax
	 */
	@Operation(summary = "IoT Receiver 등록", 
			description = "IoT Receiver를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/iot/receiver", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addIotReceiver(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotReceiverVo 객체", required=true)@RequestBody IotReceiverVo iotReceiverVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.addIotReceiverTms(req, iotReceiverVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.addIotReceiverCms(req, iotReceiverVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotReceiverVo
	 * @return
	 * @throws Exception
	 * @desc Receiver 수정 Ajax
	 */
	@Operation(summary = "IoT Receiver 수정", 
			description = "IoT Receiver 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/receiver", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateIotReceiver(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotReceiverVo 객체", required=true)@RequestBody IotReceiverVo iotReceiverVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.updateIotReceiverTms(req, iotReceiverVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.updateIotReceiverCms(req, iotReceiverVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotReceiverVo
	 * @return
	 * @throws Exception
	 * @desc 1건 삭제
	 */
	@Operation(summary = "IoT Receiver 단건 삭제", 
			description = "단건 IoT Receiver를 삭제 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/iot/receiver", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotController(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotReceiverVo 객체", required=true)@RequestBody IotReceiverVo iotReceiverVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotReceiverTms(req, iotReceiverVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.removeIotReceiverCms(req, iotReceiverVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotReceiverVoList
	 * @return
	 * @throws Exception
	 * @desc 다건 삭제
	 */
	@Operation(summary = "IoT Receiver 다건 삭제", 
			description = "다건 IoT Receiver를 삭제 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/receivers", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotReceiverList(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotReceiverVo List 객체", required=true)@RequestBody ArrayList<IotReceiverVo> iotReceiverVoList) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotReceiverListTms(req, iotReceiverVoList, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.removeIotReceiverListCms(req, iotReceiverVoList, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotGroupVo
	 * @return
	 * @throws Exception
	 * @desc Receiver 리스트 페이지로 이동
	 */
	@Operation(summary = "IoT Group 리스트 조회", 
			description = "IoT Group 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/groups", method = RequestMethod.GET)
	public ModelAndView iotGroupList(HttpServletRequest req, Locale locale, ModelAndView mav, IotGroupVo iotGroupVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotGroupListTms(req,iotGroupVo,locale));
			mav.setViewName("/iot/iotGroupTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotGroupListCms(req,iotGroupVo,locale));
			mav.setViewName("/iot/iotGroupCms");
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotGroupVo
	 * @return
	 * @throws Exception
	 * @desc IOT Group 등록 페이지로 이동
	 */
	@Operation(summary = "IoT Group 등록 페이지", 
			description = "IoT Group 등록 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/group", method = RequestMethod.GET)
	public ModelAndView addIotGroup(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotGroupWriteTms(req,locale));
			mav.setViewName("/iot/iotGroupWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotGroupWriteCms(req,locale));
			mav.setViewName("/iot/iotGroupWriteCms");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotGroupId
	 * @return
	 * @throws Exception
 	 * @desc IOT Group 수정 페이지로 이동
	 */
	@Operation(summary = "IoT Group 수정 페이지", 
			description = "IoT Group 수정 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/group/{iotGroupId}", method = RequestMethod.GET)
	public ModelAndView modifyIotGroup(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="iotGroup 아이디", in=ParameterIn.PATH, required=true)@PathVariable int iotGroupId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotGroupWriteTms(req,iotGroupId,locale));
			mav.setViewName("/iot/iotGroupWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotGroupWriteCms(req,iotGroupId,locale));
			mav.setViewName("/iot/iotGroupWriteCms");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotGroupVo
	 * @return
	 * @throws Exception
	 * @desc Group 등록 Ajax
	 */
	@Operation(summary = "IoT Group 등록", 
			description = "IoT Group을 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/group", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addIotGroup(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotGroupVo 객체", required=true)@RequestBody IotGroupVo iotGroupVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.addIotGroupTms(req, iotGroupVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.addIotGroupCms(req, iotGroupVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotGroupVo
	 * @return
	 * @throws Exception
	 * @desc Group 수정 Ajax
	 */
	@Operation(summary = "IoT Group 수정", 
			description = "IoT Group를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/group", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateIotGroup(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotGroupVo 객체", required=true)@RequestBody IotGroupVo iotGroupVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.updateIotGroupTms(req, iotGroupVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.updateIotGroupCms(req, iotGroupVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotReceiverVo
	 * @return
	 * @throws Exception
	 * @desc 1건 삭제
	 */
	@Operation(summary = "IoT Group 단건 삭제", 
			description = "단건 IoT Group를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/group", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotGroup(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotGroupVo 객체", required=true)@RequestBody IotGroupVo iotGroupVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotGroupTms(req, iotGroupVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.removeIotGroupCms(req, iotGroupVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotReceiverVoList
	 * @return
	 * @throws Exception
	 * @desc 다건 삭제
	 */
	@Operation(summary = "IoT Group 다건 삭제", 
			description = "다건 IoT Group을 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/iot/groups", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotGroupList(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotGroupVo List 객체", required=true)@RequestBody ArrayList<IotGroupVo> iotGroupVoList) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotGroupListTms(req, iotGroupVoList, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.removeIotGroupListCms(req, iotGroupVoList, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc Type/TypeAttr 리스트 페이지로 이동
	 */
	@Operation(summary = "Type/TypeAttr 리스트 조회", 
			description = "Type/TypeAttr 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/typeAttrs", method = RequestMethod.GET)
	public ModelAndView iotTypeAttrList(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotTypeAttrList(req,locale));
			mav.setViewName("/iot/iotTypeAttr");
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotTypeAttrVo
	 * @return
	 * @throws Exception
	 * @desc iotTypeAttr 등록
	 */
	@Operation(summary = "iotTypeAttr 등록", 
			description = "iotTypeAttr 등록 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/typeAttr", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addIotTypeAttr(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotTypeAttrVo 객체", required=true)@RequestBody IotTypeAttrVo iotTypeAttrVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.addIotTypeAttr(req, iotTypeAttrVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}
	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotTypeAttrVo
	 * @return
	 * @throws Exception
	 * @desc iotTypeAttr 수정 Ajax
	 */
	@Operation(summary = "iotTypeAttr 수정", 
			description = "iotTypeAttr를 수정 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/typeAttr", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateIotTypeAttr(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotTypeAttrVo 객체", required=true)@RequestBody IotTypeAttrVo iotTypeAttrVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.updateIotTypeAttr(req, iotTypeAttrVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotTypeVo
	 * @return
	 * @throws Exception
	 * @desc iotType 등록 Ajax
	 */
	@Operation(summary = "iotType 등록", 
			description = "iotType를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/type", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addIotType(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotTypeVo 객체", required=true)@RequestBody IotTypeVo iotTypeVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.addIotType(req, iotTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}


	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotTypeVo
	 * @return
	 * @throws Exception
	 * @desc iotType 수정 Ajax
	 */
	@Operation(summary = "iotType 수정", 
			description = "iotType을 수정 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/type", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateIotType(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotTypeVo 객체", required=true)@RequestBody IotTypeVo iotTypeVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.updateIotType(req, iotTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotTypeAttrVo
	 * @return
	 * @throws Exception
	 * @desc 1건 삭제
	 */
	@Operation(summary = "iotTypeAttr 단건 삭제", 
			description = "단건 iotTypeAttr를 삭제 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/typeAttr", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotTypeAttr(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotTypeAttrVo 객체", required=true)@RequestBody IotTypeAttrVo iotTypeAttrVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotTypeAttr(req, iotTypeAttrVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotTypeVo
	 * @return
	 * @throws Exception
	 * @desc 1건 삭제
	 */
	@Operation(summary = "단건 iotType 삭제", 
			description = "단건 iotType을 삭제 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/type", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotType(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotTypeVo 객체", required=true)@RequestBody IotTypeVo iotTypeVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotType(req, iotTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotTypeVo
	 * @return
	 * @throws Exception
	 * @desc Type별 Attr조회 Ajax
	 */
	@Operation(summary = "Type별 TypeAttr 리스트 조회", 
			description = "Type별 TypeAttr 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/type/{iotTypeId}", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> getIotTypeAttrByType(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotType 아이디", in=ParameterIn.PATH, required=true)@PathVariable int iotTypeId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.getIotTypeAttrListById(req, new IotTypeVo().setIotTypeId(iotTypeId), locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			return iotService.getIotTypeAttrListById(req, new IotTypeVo().setIotTypeId(iotTypeId), locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotGroupVo
	 * @return
	 * @throws Exception
	 * @desc Group별 GroupCount조회 Ajax
	 */
	@Operation(summary = "Group별 GroupCount 조회", 
			description = "Group별 GroupCount를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/groupId/{iotGroupId}", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> getIotGroupCountById(HttpServletRequest req, Locale locale, 
			@Parameter(description="iotGroup 아이디", in=ParameterIn.PATH, required=true)@PathVariable int iotGroupId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.getIotGroupById(req, new IotGroupVo().setIotGroupId(iotGroupId), locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			return iotService.getIotGroupById(req, new IotGroupVo().setIotGroupId(iotGroupId), locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}


	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotVo
	 * @return
	 * @throws Exception
	 * @desc IOT List 페이지로 이동
	 */
	@Operation(summary = "IOT List 조회", 
			description = "IOT List를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iots", method = RequestMethod.GET)
	public ModelAndView iotList(HttpServletRequest req, Locale locale, ModelAndView mav, IotVo iotVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotListTms(req,iotVo,locale));
			mav.setViewName("/iot/iotTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotListCms(req,iotVo,locale));
			mav.setViewName("/iot/iotCms");
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotVo
	 * @return
	 * @throws Exception
	 * @desc IOT 등록 페이지로 이동
	 */
	@Operation(summary = "IOT 등록 페이지", 
			description = "IOT 등록 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot", method = RequestMethod.GET)
	public ModelAndView addIot(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotWriteTms(req,locale));
			mav.setViewName("/iot/iotWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotWriteCms(req,locale));
			mav.setViewName("/iot/iotWriteCms");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param mav
	 * @param iotVo
	 * @return
	 * @throws Exception
	 * @desc IOT 수정 페이지로 이동
	 */
	@Operation(summary = "IOT 수정 페이지", 
			description = "IOT 수정 페이지를 조회 한다")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/{iotId}", method = RequestMethod.GET)
	public ModelAndView addIot(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="iot 아이디", in=ParameterIn.PATH, required=true)@PathVariable int iotId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotWriteTms(req,iotId,locale));
			mav.setViewName("/iot/iotWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotWriteCms(req,iotId,locale));
			mav.setViewName("/iot/iotWriteCms");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotVo
	 * @return
	 * @throws Exception
	 * @desc iot 등록
	 */
	@Operation(summary = "IOT 등록", 
			description = "IOT를 등록 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addIot(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotVo 객체", required=true)@RequestBody IotVo iotVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.addIotTms(req, iotVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			return iotService.addIotCms(req, iotVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotVo
	 * @return
	 * @throws Exception
	 * @desc iot 수정 Ajax
	 */
	@Operation(summary = "IOT 수정", 
			description = "IOT를 수정 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateIot(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotVo 객체", required=true)@RequestBody IotVo iotVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.updateIotTms(req, iotVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			return iotService.updateIotCms(req, iotVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotControllerVo
	 * @return
	 * @throws Exception
	 * @desc 1건 삭제
	 */
	@Operation(summary = "IOT 단건 삭제", 
			description = "단건 IOT를 삭제 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIot(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotVo 객체", in=ParameterIn.PATH, required=true)@RequestBody IotVo iotVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotTms(req, iotVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.removeIotCms(req, iotVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotVo
	 * @return
	 * @throws Exception
	 * @desc 다건 삭제
	 */
	@Operation(summary = "IOT 다건 삭제", 
			description = "다건 IOT를 삭제 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iots", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeIotList(HttpServletRequest req, Locale locale, 
			@Parameter(description="IotVo List 객체", required=true)@RequestBody ArrayList<IotVo> iotVoList) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return iotService.removeIotListTms(req, iotVoList, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return iotService.removeIotListCms(req, iotVoList, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param mav
	 * @param IotLogVo
	 * @return
	 * @throws Exception
	 * @desc IoT 로그 페이지 이동
	 */
	@Operation(summary = "IOT log 페이지", 
			description = "IOT log 페이지르 보여 준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/iot/iotLogs", method = RequestMethod.GET)
	public ModelAndView lotLogs(HttpServletRequest req, ModelAndView mav, IotLogVo iotLogVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", iotService.getIotLogListTms(req,iotLogVo,locale));
			mav.setViewName("/iot/iotLogTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", iotService.getIotLogListCms(req,iotLogVo,locale));
			mav.setViewName("/iot/iotLogCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}
}
