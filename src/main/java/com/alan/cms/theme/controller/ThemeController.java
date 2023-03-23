package com.alan.cms.theme.controller;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.service.CompanyServiceImpl;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.layout.vo.LayoutVo;
import com.alan.cms.theme.service.ThemeServiceImpl;
import com.alan.cms.theme.vo.ThemeVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="테마", description="테마 관련 api")
@Controller
public class ThemeController {
	private static final Logger logger = LoggerFactory.getLogger(ThemeController.class);

	@Autowired
	ThemeServiceImpl themeService;

	@Autowired
	MessageSource messageSource;

	@Autowired
	CompanyServiceImpl companyService;

	/**
	 * @author 김태경
	 * @param req
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc 테마 리스트 페이지로 이동
	 */
	@Operation(summary = "테마 리스트 조회", 
			description = "테마 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/themes", method = RequestMethod.GET)
	public ModelAndView themes(HttpServletRequest req, ModelAndView mav, ThemeVo themeVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", themeService.getThemeListTms(req, themeVo, locale));
			mav.setViewName("/flatform/themeTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", themeService.getThemeListCms(req, themeVo, locale));
			mav.setViewName("/flatform/themeCms");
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
	 * @desc 테마 수정 등록 페이지로 이동
	 */
	@Operation(summary = "테마 등록 페이지로 이동", 
			description = "테마 등록 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/theme", method = RequestMethod.GET)
	public ModelAndView addTheme(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", themeService.getThemeModifyInfoTms(req, new CompanyVo().setCompanyId(Integer.parseInt(req.getParameter("companyId"))),locale));
			mav.addObject("mode","ADD");
			mav.setViewName("/flatform/themeModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", themeService.getThemeModifyInfoCms(req, locale));
			mav.addObject("mode","ADD");
			mav.setViewName("/flatform/themeModifyCms");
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
	 * @desc 테마 수정 등록 페이지로 이동
	 */
	@Operation(summary = "테마 수정 페이지로 이동", 
			description = "테마 수정 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/theme/{themeId}", method = RequestMethod.GET)
	public ModelAndView modifytheme(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="테마 아이디", in=ParameterIn.PATH, required=true)@PathVariable int themeId) throws Exception{
		//사용여부가 Y 인것만 가져오기위해
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", themeService.getThemeTms(req, new ThemeVo().setThemeId(themeId), new CompanyVo().setCompanyId(Integer.parseInt(req.getParameter("companyId"))),locale));
			mav.addObject("mode","MODIFY");
			mav.setViewName("/flatform/themeModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", themeService.getThemeCms(req, new ThemeVo().setThemeId(themeId),locale));
			mav.addObject("mode","MODIFY");
			mav.setViewName("/flatform/themeModifyCms");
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
	 * @param themeVo
	 * @return
	 * @throws Exception
	 * @desc 테마정보를 등록한다.
	 */
	@Operation(summary = "테마 정보 등록", 
			description = "테마 정보를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/theme", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addThemeProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="ThemeVo 객체", required=true)@RequestBody ThemeVo themeVo) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap =  themeService.addThemeTms(req,locale,themeVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			resultMap =  themeService.addThemeCms(req,locale,themeVo);
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param themeVo
	 * @return
	 * @throws Exception
	 * @desc 테마정보를 수정한다.
	 */
	@Operation(summary = "테마 정보 수정", 
			description = "테마 정보를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/theme", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyThemeProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="ThemeVo 객체", required=true)@RequestBody ThemeVo themeVo) throws Exception{
		return themeService.updateTheme(req,locale,themeVo);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param themeVo
	 * @return
	 * @throws Exception
	 * @desc 테마정보를 삭제한다.
	 */
	@Operation(summary = "테마 정보 삭제", 
			description = "테마 정보를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/theme", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeThemeProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="ThemeVo 객체", required=true)@RequestBody ThemeVo themeVo) throws Exception{
		return themeService.removeTheme(req,locale,themeVo);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param themeVo
	 * @return
	 * @throws Exception
	 * @desc 테마 수정 또는 등록 페이지 에서 콤보박스로 회사 또는 템플릿 타입을 선택시 템플릿 리스트를 가져온다.
	 */
	@Operation(summary = "템플릿 리스트 조회", 
			description = "테마 수정 또는 등록 페이지 에서 콤보박스로 회사 또는 템플릿 타입을 선택시 템플릿 리스트를 가져온다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/theme/layout", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> themeLayoutProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="LayoutVo 객체", required=true)@RequestBody LayoutVo layoutVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return themeService.getLayoutByCompanyTypeTms(req,locale,layoutVo);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return themeService.getLayoutByCompanyTypeCms(req,locale,layoutVo);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}

	}

	/**
	 * @author 정지원
	 * @param mRequest
	 * @return
	 * @throws Exception
	 * @desc 이미지 파일 업로드
	 */
	@Operation(summary = "테마 이미지 파일 업로드", 
			description = "테마 이미지 파일을 업로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/theme/fileUpload", method=RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> fileUpload(MultipartHttpServletRequest mRequest,HttpServletRequest request,HttpServletResponse response,Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo accountVo = (AccountVo) request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return themeService.addThemeResource(mRequest,request,response,locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return themeService.addThemeResource(mRequest,request,response,locale);
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}
	}

}

