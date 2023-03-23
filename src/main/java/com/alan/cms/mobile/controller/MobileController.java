package com.alan.cms.mobile.controller;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.mobile.service.MobileServiceImpl;
import com.alan.cms.mobile.vo.MobileVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="모바일", description="모바일 관련 api")
@Controller
public class MobileController {

	@Autowired
	MobileServiceImpl mobileService;

	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @param mobileVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 모바일 메뉴 목록 리스트 조회 TMS,CMS
	 */
	@Operation(summary = "모바일 메뉴 목록 리스트 조회", 
			description = "모바일 메뉴 목록 리스트를 조회한다")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/mobiles", method = RequestMethod.GET)
	public ModelAndView mobileMenus(HttpServletRequest req, ModelAndView mav, MobileVo mobileVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", mobileService.getMobileMenuListTms(req, mobileVo, locale));
			mav.setViewName("/flatform/mobileTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", mobileService.getMobileMenuListCms(req, mobileVo, locale));
			mav.setViewName("/flatform/mobileCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}


	/**
	 * @author 김태경
	 * @param req
	 * @param mobileVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 모바일 메뉴 삭제 ( 컨텐츠 같이 삭제 ) TMS,CMS
	 */
	@Operation(summary = "모바일 메뉴 삭제", 
			description = "모바일 메뉴를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/mobiles", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeMobileMenuProc (HttpServletRequest req, 
			@Parameter(description="MobileVo 객체", required=true)@RequestBody MobileVo mobileVo, Locale locale) throws Exception{
		AccountVo account = (AccountVo)req.getAttribute("user");
		if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return mobileService.removeMobileMenuTms(req, mobileVo, locale);
		}else if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return mobileService.removeMobileMenuCms(req, mobileVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

	}

	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 모바일 메뉴 등록 페이지 이동 TMS,CMS
	 */
	@Operation(summary = "모바일 메뉴 등록 페이지", 
			description = "모바일 메뉴 등록 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/mobile", method = RequestMethod.GET)
	public ModelAndView addMobileMenu(HttpServletRequest req, ModelAndView mav, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", mobileService.getMobileMenuTms(req, 0, locale));
			mav.setViewName("/flatform/mobileModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", mobileService.getMobileMenuCms(req, 0, locale));
			mav.setViewName("/flatform/mobileModifyCms");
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
	 * @param mav
	 * @param mobileMenuId
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 모바일 메뉴 수정 페이지 이동 TMS,CMS
	 */
	@Operation(summary = "모바일 메뉴 수정 페이지 이동", 
			description = "모바일 메뉴 수정 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/mobile/{mobileMenuId}", method = RequestMethod.GET)
	public ModelAndView modifyMobileMenu(HttpServletRequest req, ModelAndView mav, 
			@Parameter(description="mobileMenu 아이디", in=ParameterIn.PATH, required=true)@PathVariable int mobileMenuId, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", mobileService.getMobileMenuTms(req, mobileMenuId, locale));
			mav.setViewName("/flatform/mobileModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", mobileService.getMobileMenuCms(req, mobileMenuId, locale));
			mav.setViewName("/flatform/mobileModifyCms");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}

		return mav;
	}

	@Operation(summary = "모바일 메뉴 수정", 
			description = "모바일 메뉴를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/mobile/write", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> modifyResourceProc(HttpServletRequest req, 
			@Parameter(description="MobileVo 객체", required=true)@ModelAttribute MobileVo mobileVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = mobileService.updateMobileMenuProcTms(req, mobileVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			resultMap = mobileService.updateMobileMenuProcCms(req, mobileVo, locale);
		}
		return resultMap;
	}

}
