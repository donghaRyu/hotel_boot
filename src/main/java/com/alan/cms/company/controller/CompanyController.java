package com.alan.cms.company.controller;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.context.annotation.RequestScope;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.company.service.CompanyServiceImpl;
import com.alan.cms.company.vo.CompanyVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="업체", description="업체 관련 api")
@Controller
public class CompanyController {

	private static final Logger logger = LoggerFactory.getLogger(CompanyController.class);

	@Autowired
	CompanyServiceImpl companyService;
	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param pageVo
	 * @return
	 * @throws Exception
	 * @desc company.jsp 회사 타입 리스트 정보
	 */
	@Operation(summary = "업체 리스트 조회", description = "업체 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/companys", method = RequestMethod.GET)
	public ModelAndView companys(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		mav.addObject("data", companyService.selectCompanyTypeList(req, locale));
		mav.setViewName("/solution/company");
		return mav;
	}
	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc 회사 타입 정보 비동기 리턴
	 */
	@Operation(summary = "업체 타입 정보 조회", description = "업체 타입 정보를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/companys/type", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> companyTypeProc(HttpServletRequest req, Locale locale) throws Exception{
		return companyService.selectCompanyTypeList(req, locale);
	}
	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 회사정보를 등록 또는 수정한다.
	 */
	@Operation(summary = "업체 트리 정보 조회", description = "자회사 등 업체 트리를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/companys/tree", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> companyTreeProc(HttpServletRequest req, Locale locale) throws Exception{
		return companyService.selectTreeCompanyList(req, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @return
	 * @throws Exception
	 * @desc 도로명 주소 검색 api 연동 페이지
	 */
	@Operation(summary = "도로명 주소검색 api 페이지", description = "도로명 주소검색 api 페이지를 보여준다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestScope
	@RequestMapping(value = "/addrSearchPopup", method = {RequestMethod.GET, RequestMethod.POST})
	public String addrSeachPopup(HttpServletRequest req, HttpServletResponse res) throws Exception{
		return "/common/addrSearchPopup";
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 회사정보를 등록 한다.
	 */
	@Operation(summary = "업체 정보 등록", description = "업체 정보를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/companys", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addCompanyProc(HttpServletRequest req,
			@Parameter(description="CompanyVo 객체", required=true)@RequestBody CompanyVo companyVo, Locale locale) throws Exception{
		return companyService.addCompany(req, companyVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 회사정보를 수정한다.
	 */
	@Operation(summary = "업체 정보 수정", description = "업체 정보를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	
	@RequestMapping(value = "/companys", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateCompanyProc(HttpServletRequest req,
			@Parameter(description="CompanyVo 객체", required=true)@RequestBody CompanyVo companyVo, Locale locale) throws Exception{
		return companyService.updateCompany(req, companyVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 회사정보를 삭제 처리 한다.
	 */
	@Operation(summary = "업체 정보 삭제", description = "업체 정보를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/companys", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeCompanyProc(HttpServletRequest req,
			@Parameter(description="CompanyVo 객체", required=true)@RequestBody CompanyVo companyVo, Locale locale) throws Exception{
		return companyService.removeCompany(req, companyVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 회사정보의 그룹정보를 수정한다 (드래드 앤 드랍)
	 */
	@Operation(summary = "업체 그룹 정보 수정", description = "업체 그룹 정보를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/companys/group", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateCompanyGroupProc(HttpServletRequest req,
			@Parameter(description="CompanyVo 객체", required=true)@RequestBody CompanyVo companyVo, Locale locale) throws Exception{
		return companyService.updateCompanyGroup(req, companyVo, locale);
	}

}
