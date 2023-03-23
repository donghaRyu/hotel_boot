 package com.alan.cms.release.controller;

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

import com.alan.cms.release.service.ReleaseServiceImpl;
import com.alan.cms.release.vo.ReleaseVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="배포", description="배포 관련 api")
@Controller
public class ReleaseController {

	@Autowired
	ReleaseServiceImpl releaseService;

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param releaseVo
	 * @return
	 * @throws Exception
	 * @desc 앱 배포 리스트 가져오기
	 */
	@Operation(summary = "앱 배포 리스트 조회", 
			description = "앱 배포 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/releases", method = RequestMethod.GET)
	public ModelAndView releases(HttpServletRequest req, Locale locale, ModelAndView mav, ReleaseVo releaseVo) throws Exception{
		mav.addObject("data", releaseService.getReleaseList(req, releaseVo, locale));
		mav.setViewName("/solution/release");
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param releaseVo
	 * @return
	 * @throws Exception
	 * @desc 앱 배포 등록 페이지로 이동
	 */
	@Operation(summary = "앱 배포 등록 페이지로 이동", 
			description = "앱 배포 등록 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/release", method = RequestMethod.GET)
	public ModelAndView addRelease(HttpServletRequest req, Locale locale, ModelAndView mav, ReleaseVo releaseVo) throws Exception{
		mav.addObject("data", releaseService.getReleaseInfo(req, new ReleaseVo() , locale));
		mav.setViewName("/solution/releaseWrite");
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
	 * @param appReleaseId
	 * @return
	 * @throws Exception
	 * @desc 앱 배포 수정 페이지로 이동
	 */
	@Operation(summary = "앱 배포 수정 페이지로 이동", 
			description = "앱 배포 수정 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/release/{appReleaseId}", method = RequestMethod.GET)
	public ModelAndView modifyRelease(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="앱 배포 아이디",in=ParameterIn.PATH, required=true)@PathVariable int appReleaseId) throws Exception{
		mav.addObject("data", releaseService.getReleaseInfo(req, new ReleaseVo().setAppReleaseId(appReleaseId), locale));
		mav.setViewName("/solution/releaseWrite");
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
	 * @param releaseVo
	 * @return
	 * @throws Exception
	 * @desc 앱 배포 파일및 정보 등록
	 */
	@Operation(summary = "앱 배포 파일 및 정보 등록", 
			description = "앱 배포 파일 및 정보 등록")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/release/write", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addReleaseProc(HttpServletRequest req, 
			@Parameter(description="ReleaseVo 객체", required=true)@ModelAttribute ReleaseVo releaseVo, Locale locale) throws Exception{
		return releaseService.addRelease(req, releaseVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param releaseVo
	 * @return
	 * @throws Exception
	 * @desc 앱 배포 파일 및 정보 수정
	 */
	@Operation(summary = "앱 배포 파일 및 정보 수정", 
			description = "앱 배포 파일 및 정보 수정")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/release/modify", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> modifyReleaseProc(HttpServletRequest req, 
			@Parameter(description="ReleaseVo 객체", required=true)@ModelAttribute ReleaseVo releaseVo, Locale locale) throws Exception{
		return releaseService.modifyRelease(req, releaseVo, locale);
	}

	/**
	 * @author 김태경
	 * @param mRequest
	 * @param request
	 * @param files
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 배포 정보를 삭제 한다.
	 */
	@Operation(summary = "앱 배포 정보 삭제", 
			description = "앱 배포 정보 삭제")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/release", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeReleaseProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="ReleaseVo 객체", required=true)@RequestBody ReleaseVo releaseVo) throws Exception{
		return releaseService.removeRelease(req, releaseVo, locale);
	}
}
