package com.alan.cms.position.controller;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.position.service.PositionServiceImpl;
import com.alan.cms.position.vo.RoomBuildingTypeVo;
import com.alan.cms.position.vo.RoomFloorTypeVo;
import com.alan.cms.position.vo.RoomTypeVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="공간 관리", description="공간 관리 관련 api")
@Controller
public class PositionController {

	private static final Logger logger = LoggerFactory.getLogger(PositionController.class);

	@Autowired
	PositionServiceImpl positionService;



	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param accountVo
	 * @return
	 * @throws Exception
	 * @desc 공간 관리 페이지 이동
	 */
	@Operation(summary = "공간 관리 페이지", 
			description = "공간 관리 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/positions", method = RequestMethod.GET)
	public ModelAndView position(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		//통합 관리자
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", positionService.getPositionPageInfoByAccountType(req, locale));
			mav.setViewName("/position/positionTms");
		//가맹점주
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.setViewName("/position/positionCms");
		//광고주
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param companyVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc companyId 값으로 등록된 공간정보 리스트 정보를 불러온다.
	 */
	@Operation(summary = "companyId 값으로 등록된 공간정보 리스트 정보 조회", 
			description = "companyId 값으로 등록된 공간정보 리스트 정보를 불러온다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/position/info", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> positionInfoProc (HttpServletRequest req, 
			@Parameter(description="CompanyVo 객체", required=true)@RequestBody CompanyVo companyVo, Locale locale) throws Exception{
		return positionService.getPositionInfoByCompanyId(req, companyVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param companyVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc companyId 값으로 등록된 공간정보 리스트 정보를 불러온다.
	 */
	@Operation(summary = "현재 접속한 가맹점회원의 공간정보 조회", 
			description = "현재 접속한 가맹점회원의 공간정보를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/position/companyInfo", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> positionCompanyInfoProc (HttpServletRequest req, Locale locale) throws Exception{
		return positionService.getCompanyPositionInfo(req, locale);
	}

	@Operation(summary = "건물 코드 등록", 
			description = "건물 코드를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	//addCode  오버로딩 시작
	@RequestMapping(value = "/position/roomBuildingTypeList", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomBuildingTypeVo 객체", required=true)@RequestBody RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.addCodeTms(req, roomBuildingTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.addCodeCms(req, roomBuildingTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	@Operation(summary = "층 코드 등록", 
			description = "층 코드를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	//수정
	@RequestMapping(value = "/position/roomFloorTypeList", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomFloorTypeVo 객체", required=true)@RequestBody RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.addCodeTms(req, roomFloorTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.addCodeCms(req, roomFloorTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	@Operation(summary = "방 코드 등록", 
			description = "방 코드를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/position/roomTypeList", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomTypeVo 객체", required=true)@RequestBody RoomTypeVo roomTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.addCodeTms(req, roomTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.addCodeCms(req, roomTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}
	//-- addCode  오버로딩 끝


	// updateCode 오버로딩 시작
	@Operation(summary = "건물 코드 수정", 
			description = "건물 코드를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/position/roomBuildingTypeList", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomBuildingTypeVo 객체", required=true)@RequestBody RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.updateCodeTms(req, roomBuildingTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.updateCodeCms(req, roomBuildingTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	@Operation(summary = "층 코드 수정", 
			description = "층 코드를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/position/roomFloorTypeList", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomFloorTypeVo 객체", required=true)@RequestBody RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.updateCodeTms(req, roomFloorTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.updateCodeCms(req, roomFloorTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	@Operation(summary = "방 코드 수정", 
			description = "방 코드를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/position/roomTypeList", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomTypeVo 객체", required=true)@RequestBody RoomTypeVo roomTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.updateCodeTms(req, roomTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.updateCodeCms(req, roomTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}
	//-- updateCode 오버로딩 끝

	@Operation(summary = "건물 코드 삭제", 
			description = "건물 코드를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	// deleteCode 오버로딩 시작
	@RequestMapping(value = "/position/roomBuildingTypeList", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomBuildingTypeVo 객체", required=true)@RequestBody RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.removeCodeTms(req, roomBuildingTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.removeCodeCms(req, roomBuildingTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

	}

	@Operation(summary = "층 코드 삭제", 
			description = "층 코드를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/position/roomFloorTypeList", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomFloorTypeVo 객체", required=true)@RequestBody RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.removeCodeTms(req, roomFloorTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.removeCodeCms(req, roomFloorTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

	}

	@Operation(summary = "방 코드 삭제", 
			description = "방 코드를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/position/roomTypeList", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeCodeProc(HttpServletRequest req, 
			@Parameter(description="RoomTypeVo 객체", required=true)@RequestBody RoomTypeVo roomTypeVo, Locale locale) throws Exception{
		AccountVo session = (AccountVo)req.getAttribute("user");
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return positionService.removeCodeTms(req, roomTypeVo, locale);
		}else if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return positionService.removeCodeCms(req, roomTypeVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}
}
