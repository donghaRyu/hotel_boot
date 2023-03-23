package com.alan.cms.account.controller;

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

import com.alan.cms.account.service.AccountServiceImpl;
import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.log.vo.AccountLoginLogVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="계정", description="계정 관련 api")
@Controller
public class AccountController {

	private static final Logger logger = LoggerFactory.getLogger(AccountController.class);

	@Autowired
	AccountServiceImpl accountService;

	/**
	 * @author 이형식 --> 김태경 수정
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 관리자리스트  페이지로 이동 (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "관리자 리스트 조회", description = "관리자 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/accounts", method = RequestMethod.GET)
	public ModelAndView accounts(HttpServletRequest req, Locale locale, ModelAndView mav, AccountVo accountVo) throws Exception{
		AccountVo account = (AccountVo)req.getAttribute("user");
		if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", accountService.getAccountListTms(req,accountVo,locale));
			mav.setViewName("/account/accountListTms");
		}else if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", accountService.getAccountListCms(req,accountVo,locale));
			mav.setViewName("/account/accountListCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 이형식 --> 김태경 수정
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 관리자 수정 페이지로 이동 (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "관리자 수정 페이지", description = "관리자 수정 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/account/{accountId}", method = RequestMethod.GET)
	public ModelAndView modifyAccount(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="관리자 아이디", in=ParameterIn.PATH, required=true)@PathVariable int accountId) throws Exception{
		AccountVo account = (AccountVo)req.getAttribute("user");
		if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			AccountVo accountVo = new AccountVo().setAccountId(accountId);
			HashMap<String,Object> resultMap = accountService.selectAccountByIdTms(req,accountVo,locale);
			if(resultMap.get("result").equals( Constant.XHR_REQUEST_FAIL)) {
				mav.setViewName("/error/404");
				return mav;
			}
			mav.addObject("data", resultMap);
			mav.setViewName("/account/accountWriteTms");
		}else if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			AccountVo accountVo = new AccountVo().setAccountId(accountId);
			HashMap<String,Object> resultMap = accountService.selectAccountByIdCms(req,accountVo,locale);
			if(resultMap.get("result").equals( Constant.XHR_REQUEST_FAIL)) {
				mav.setViewName("/error/404");
				return mav;
			}
			mav.addObject("data", resultMap);
			mav.setViewName("/account/accountWriteCms");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}

		return mav;
	}


	/**
	 * @author 이형식 --> 김태경 수정
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 관리자 등록 페이지로 이동 (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "관리자 등록 페이지", description = "관리자 등록 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/account", method = RequestMethod.GET)
	public ModelAndView addAccount(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo account = (AccountVo)req.getAttribute("user");
		if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", accountService.getAccountTypeList(req,locale));
			mav.setViewName("/account/accountWriteTms");
		}else if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.setViewName("/account/accountWriteCms");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 이형식 --> 김태경 수정
	 * @param req
	 * @param accountVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc account 1건의 데이터를 변경한다. (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "관리자 정보 수정", description = "관리자 정보를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/account", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyAccountProc (HttpServletRequest req, 
			@Parameter(description="AccountVo 객체", required=true)@RequestBody AccountVo accountVo, Locale locale) throws Exception{
		AccountVo account = (AccountVo)req.getAttribute("user");
		if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return accountService.updateAccountTms(req, accountVo, locale);
		}else if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return accountService.updateAccountCms(req, accountVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 이형식 --> 김태경 수정
	 * @param req
	 * @param accountVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc account을 신규 생성한다. (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "관리자 신규 등록", description = "관리자 정보를 신규 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/account", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addAccountProc (HttpServletRequest req, 
			@Parameter(description="AccountVo 객체", required=true)@RequestBody AccountVo accountVo, Locale locale) throws Exception{
		AccountVo account = (AccountVo)req.getAttribute("user");
		if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return accountService.addAccountTms(req, accountVo, locale);
		}else if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return accountService.addAccountCms(req, accountVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

	}

	/**
	 * @author 이형식 --> 김태경 수정
	 * @param req
	 * @param accountVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc account 1건의 데이터를 삭제한다. (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "관리자 정보 단건 삭제", description = "단건 관리자 정보를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/account", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeAccountProc (HttpServletRequest req, 
			@Parameter(description="AccountVo 객체", required=true)@RequestBody AccountVo accountVo, Locale locale) throws Exception{
		AccountVo account = (AccountVo)req.getAttribute("user");
		if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return accountService.removeAccountTms(req, accountVo, locale);
		}else if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return accountService.removeAccountCms(req, accountVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

	}

	/**
	 * @author 이형식 --> 김태경 수정
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc log리스트  페이지로 이동 (통합관리자, 가맹점 관리자)
	 */
	@Operation(summary = "로그인 log 페이지", description = "로그인 log 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/loginLogs", method = RequestMethod.GET)
	public ModelAndView loginLogs(HttpServletRequest req, Locale locale, ModelAndView mav, AccountLoginLogVo accountLoginLogVo) throws Exception{
		AccountVo account = (AccountVo)req.getAttribute("user");
		if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", accountService.getLoginLogListTms(req,accountLoginLogVo,locale));
			mav.setViewName("/account/loginLogTms");
		}else if(account.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", accountService.getLoginLogListCms(req,accountLoginLogVo,locale));
			mav.setViewName("/account/loginLogCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}
}
