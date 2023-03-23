package com.alan.cms.code.controller;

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

import com.alan.cms.code.service.CodeServiceImpl;
import com.alan.cms.code.vo.AccountTypeVo;
import com.alan.cms.code.vo.AppTypeVo;
import com.alan.cms.code.vo.DisplayTypeVo;
import com.alan.cms.code.vo.ResourceTypeVo;
import com.alan.cms.room.vo.RoomVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="코드/기기/앱/리소스 관련", description="코드/기기/앱/리소스 관련 api")
@Controller
public class CodeController {

	private static final Logger logger = LoggerFactory.getLogger(CodeController.class);

	@Autowired
	CodeServiceImpl codeService;

	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc 코드 리스트 페이지로 이동
	 */
	@Operation(summary = "코드 리스트 조회", description = "코드 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/codes", method = RequestMethod.GET)
	public ModelAndView codes(HttpServletRequest req, ModelAndView mav, RoomVo roomVo, Locale locale) throws Exception{
		mav.addObject("data", codeService.getCodeData(req,locale));
		mav.setViewName("/solution/code");
		return mav;
	}

	//accountType CRUD
	@Operation(summary = "계정 타입 수정", description = "계정 타입을 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/code/accountType", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyAccountTypeProc(HttpServletRequest req, 
			@Parameter(description="AccountTypeVo 객체", required=true)@RequestBody AccountTypeVo  accountTypeVo, Locale locale) throws Exception{
		return codeService.modifyAccountType(req, accountTypeVo, locale);
	}

	@Operation(summary = "계정 타입 제거", description = "계정 타입을 제거한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/code/accountType", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeAccountTypeProc(HttpServletRequest req,
			@Parameter(description="AccountTypeVo 객체", required=true)@RequestBody AccountTypeVo accountTypeVo, Locale locale) throws Exception{
		return codeService.removeAccountTypeCode(req, accountTypeVo, locale);
	}

	@Operation(summary = "계정 타입 등록", description = "계정 타입을 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/code/accountType", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addAccountTypeProc(HttpServletRequest req, 
			@Parameter(description="AccountTypeVo 객체", required=true)@RequestBody AccountTypeVo accountTypeVo, Locale locale) throws Exception{
		return codeService.addAccountTypeCode(req, accountTypeVo, locale);
	}
	//accountType CRUD 끝



	//appType CRUD
	@Operation(summary = "앱 타입 수정", description = "앱 타입을 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/code/appType", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyAppTypeProc(HttpServletRequest req, 
			@Parameter(description="AppTypeVo 객체", required=true)@RequestBody AppTypeVo appTypeVo, Locale locale) throws Exception{
		return codeService.modifyAppType(req, appTypeVo, locale);
	}

	@Operation(summary = "앱 타입 제거", description = "앱 타입을 제거한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/code/appType", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeAppTypeProc(HttpServletRequest req, 
			@Parameter(description="AppTypeVo 객체", required=true)@RequestBody AppTypeVo appTypeVo, Locale locale) throws Exception{
		return codeService.removeAppTypeCode(req, appTypeVo, locale);
	}

	@Operation(summary = "앱 타입 추가", description = "앱 타입을 추가한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/code/appType", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addAppTypeProc(HttpServletRequest req, 
			@Parameter(description="AppTypeVo 객체", required=true)@RequestBody AppTypeVo appTypeVo, Locale locale) throws Exception{
		return codeService.addAppTypeCode(req, appTypeVo, locale);
	}
	//appType CRUD 끝

	@Operation(summary = "기기 타입 수정", description = "기기 타입을 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	//display type
	@RequestMapping(value = "/code/displayType", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyDisplayTypeProc(HttpServletRequest req, 
			@Parameter(description="DisplayTypeVo 객체", required=true)@RequestBody DisplayTypeVo displayTypeVo, Locale locale) throws Exception{
		return codeService.modifyDisplayType(req, displayTypeVo, locale);
	}

	@Operation(summary = "기기 타입 제거", description = "기기 타입을 제거한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/code/displayType", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeDisplayTypeProc(HttpServletRequest req, 
			@Parameter(description="DisplayTypeVo 객체", required=true)@RequestBody DisplayTypeVo displayTypeVo, Locale locale) throws Exception{
		return codeService.removeDisplayTypeCode(req, displayTypeVo, locale);
	}

	@Operation(summary = "기기 타입 추가", description = "기기 타입을 추가한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/code/displayType", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addDisplayTypeProc(HttpServletRequest req, 
			@Parameter(description="DisplayTypeVo 객체", required=true)@RequestBody DisplayTypeVo displayTypeVo, Locale locale) throws Exception{
		return codeService.addDisplayTypeCode(req, displayTypeVo, locale);
	}
	//display type 끝

	@Operation(summary = "리소스 타입 수정", description = "리소스 타입을 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	//resource type CRUD
	@RequestMapping(value = "/code/resourceType", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyResourceTypeProc(HttpServletRequest req, 
			@Parameter(description="ResourceTypeVo 객체", required=true)@RequestBody ResourceTypeVo resourceTypeVo, Locale locale) throws Exception{
		return codeService.modifyResourceType(req, resourceTypeVo, locale);
	}

	@Operation(summary = "리소스 타입 제거", description = "리소스 타입을 제거한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/code/resourceType", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeResourceTypeProc(HttpServletRequest req, 
			@Parameter(description="ResourceTypeVo 객체", required=true)@RequestBody ResourceTypeVo resourceTypeVo, Locale locale) throws Exception{
		return codeService.removeResourceTypeCode(req, resourceTypeVo, locale);
	}

	@Operation(summary = "리소스 타입 추가", description = "기기 타입을 추가한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/code/resourceType", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addResourceTypeProc(HttpServletRequest req, 
			@Parameter(description="ResourceTypeVo 객체", required=true)@RequestBody ResourceTypeVo resourceTypeVo, Locale locale) throws Exception{
		return codeService.addResourceTypeCode(req, resourceTypeVo, locale);
	}
	//resource type CRUD 끝
}
