package com.alan.cms.display.controller;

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
import com.alan.cms.display.service.DisplayServiceImpl;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.log.vo.DisplayLoginLogVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="디스플레이", description="디스플레이 관련 api")
@Controller
public class DisplayController {

	private static final Logger logger = LoggerFactory.getLogger(DisplayController.class);


	@Autowired
	DisplayServiceImpl displayService;

	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @param roomVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 목록 페이지로 이동 TMS,CMS
	 */
	@Operation(summary = "디스플레이 리스트 조회", description = "디스플레이 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/displays", method = RequestMethod.GET)
	public ModelAndView displays(HttpServletRequest req, ModelAndView mav, DisplayVo displayVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", displayService.getDisplayListTms(req, displayVo,locale));
			mav.setViewName("/flatform/displayTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", displayService.getDisplayListCms(req, displayVo,locale));
			mav.setViewName("/flatform/displayCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 등록페이지로 이동 TMS,CMS
	 */
	@Operation(summary = "디스플레이 등록 페이지", description = "디스플레이 등록 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/display", method = RequestMethod.GET)
	public ModelAndView addDisplay(HttpServletRequest req, ModelAndView mav, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", displayService.getDisplayTms(req, locale));
			mav.setViewName("/flatform/displayModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", displayService.getDisplayCms(req, locale));
			mav.setViewName("/flatform/displayModifyCms");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	@Operation(summary = "방, 테마 정보 조회", description = "특정 업체의 방과 테마 정보를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/display/roomAndThemeInfo/{companyId}" ,method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> getRoomAndThemeByCompanyId(HttpServletRequest req, Locale locale, 
			@Parameter(description="업체 아이디", in=ParameterIn.PATH, required=true)@PathVariable int companyId) throws Exception{
		return displayService.getRoomAndThemeByCompanyId(req,locale,companyId);
	}




	/**
	 *@author 김태경
	 * @param req
	 * @param locale
	 * @param roomVo
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 정보를 등록 한다. TMS,CMS
	 */
	@Operation(summary = "디스플레이 정보 등록", description = "디스플레이 정보를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/display", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addDisplayProc(HttpServletRequest req, Locale locale,
			@Parameter(description="DisplayVo 객체", required=true)@RequestBody DisplayVo displayVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return displayService.addDisplayTms(req, locale, displayVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return displayService.addDisplayCms(req, locale, displayVo);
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
	 * @param mav
	 * @param displayId
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 수정페이지로 이동. TMS,CMS
	 */
	@Operation(summary = "디스플레이 수정 페이지", description = "디스플레이 수정 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/display/{displayId}", method = RequestMethod.GET)
	public ModelAndView modifyDisplay(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="Display 아이디", in=ParameterIn.PATH, required=true)@PathVariable int displayId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", displayService.getDisplayTms(req, locale, displayId));
			mav.setViewName("/flatform/displayModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", displayService.getDisplayCms(req, locale, displayId));
			mav.setViewName("/flatform/displayModifyCms");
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
	 * @param displayVo
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 정보를 수정한다.
	 */
	@Operation(summary = "디스플레이 정보 수정", description = "디스플레이 정보를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/display", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyDisplayProc(HttpServletRequest req, Locale locale,
			@Parameter(description="DisplayVo 객체", required=true)@RequestBody DisplayVo displayVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return displayService.updateDisplayTms(req, locale, displayVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return displayService.updateDisplayCms(req, locale, displayVo);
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
	 * @param displayVo
	 * @return
	 * @throws Exception
	 * @desc 1건의 디스플레이 정보를 삭제한다 TMS,CMS
	 */
	@Operation(summary = "단건 디스플레이 정보 삭제", description = "단건 디스플레이 정보를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/display", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeDisplayProc(HttpServletRequest req, Locale locale,
			@Parameter(description="DisplayVo 객체", required=true)@RequestBody DisplayVo displayVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return displayService.removeDisplayTms(req, locale, displayVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return displayService.removeDisplayCms(req, locale, displayVo);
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
	 * @param displayVoList
	 * @return
	 * @throws Exception
	 * @desc 여러건의 디스플레이 정보를 삭제한다 TMS,CMS
	 */
	@Operation(summary = "다건 디스플레이 정보 삭제", description = "다건 디스플레이 정보를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/displays", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeDisplaysProc(HttpServletRequest req, Locale locale,
			@Parameter(description="DisplayVo List 객체", required=true)@RequestBody ArrayList<DisplayVo> displayVoList) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return displayService.removeDisplayListTms(req, locale, displayVoList);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return displayService.removeDisplayListCms(req, locale, displayVoList);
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
	 * @desc DisplayLog 로그 페이지 이동
	 */
	@Operation(summary = "디스플레이 로그 조회", description = "디스플레이 로그를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/display/displayLogs", method = RequestMethod.GET)
	public ModelAndView lotLogs(HttpServletRequest req, ModelAndView mav, DisplayLoginLogVo displayLoginLogVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", displayService.getDisplayLogListTms(req,displayLoginLogVo,locale));
			mav.setViewName("/flatform/displayLoginLogTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", displayService.getDisplayLogListCms(req,displayLoginLogVo,locale));
			mav.setViewName("/flatform/displayLoginLogCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 정지원
	 * @param req
	 * @return
	 * @throws Exception
	 * @desc Display Send Reset SocketMessage
	 */
	@Operation(summary = "디스플레이 리셋", description = "소켓을 통해 리셋 메시지를 전달하여 디스플레이 리셋을 실행한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/display/reset", method = RequestMethod.POST)
	public HashMap<String,Object> lotLogs(HttpServletRequest req, 
			@Parameter(description="소켓 message 객체", required=true)@RequestBody HashMap<String,Object> message, Locale locale ) throws Exception{
		return displayService.sendResetMessage(req, message, locale);
	}

}
