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
	@RequestMapping(value = "/release/{appReleaseId}", method = RequestMethod.GET)
	public ModelAndView modifyRelease(HttpServletRequest req, Locale locale, ModelAndView mav, @PathVariable int appReleaseId) throws Exception{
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
	@RequestMapping(value = "/release/write", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addReleaseProc(HttpServletRequest req, @ModelAttribute ReleaseVo releaseVo, Locale locale) throws Exception{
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
	@RequestMapping(value = "/release/modify", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> modifyReleaseProc(HttpServletRequest req, @ModelAttribute ReleaseVo releaseVo, Locale locale) throws Exception{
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
	@RequestMapping(value = "/release", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeReleaseProc(HttpServletRequest req, Locale locale, @RequestBody ReleaseVo releaseVo) throws Exception{
		return releaseService.removeRelease(req, releaseVo, locale);
	}
}
