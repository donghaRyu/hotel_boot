package com.alan.cms.multiLang.controller;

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

import com.alan.cms.multiLang.service.MultiLangServiceImpl;
import com.alan.cms.multiLang.vo.MultiLangVo;

@Controller
public class MultiLangController {

	@Autowired
	MultiLangServiceImpl multiLangService;

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param MultiLangVo
	 * @return
	 * @throws Exception
	 * @desc 다국어 리스트 가져오기
	 */
	@RequestMapping(value = "/multiLangs", method = RequestMethod.GET)
	public ModelAndView multiLangs(HttpServletRequest req, Locale locale, ModelAndView mav, MultiLangVo multiLangVo) throws Exception{
		mav.addObject("data", multiLangService.getMultiLangList(req, multiLangVo, locale));
		mav.setViewName("/solution/multiLang");
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param MultiLangVo
	 * @return
	 * @throws Exception
	 * @desc 앱 배포 등록 페이지로 이동
	 */
	@RequestMapping(value = "/multiLang", method = RequestMethod.GET)
	public ModelAndView addMultiLang(HttpServletRequest req, Locale locale, ModelAndView mav, MultiLangVo multiLangVo) throws Exception{
		mav.addObject("data", multiLangService.getMultiLangInfo(req, new MultiLangVo() , locale));
		mav.setViewName("/solution/multiLangModify");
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
	@RequestMapping(value = "/multiLang/{multiLangId}", method = RequestMethod.GET)
	public ModelAndView modifyMultiLang(HttpServletRequest req, Locale locale, ModelAndView mav, @PathVariable int multiLangId) throws Exception{
		mav.addObject("data", multiLangService.getMultiLangInfo(req, new MultiLangVo().setMultiLangId(multiLangId), locale));
		mav.setViewName("/solution/multiLangModify");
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
	 * @param MultiLangVo
	 * @return
	 * @throws Exception
	 * @desc 앱 배포 파일및 정보 등록
	 */
	@RequestMapping(value = "/multiLang", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addMultiLangProc(HttpServletRequest req, @RequestBody MultiLangVo multiLangVo, Locale locale) throws Exception{
		return multiLangService.addMultiLang(req, multiLangVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param MultiLangVo
	 * @return
	 * @throws Exception
	 * @desc 앱 배포 파일 및 정보 수정
	 */
	@RequestMapping(value = "/multiLang", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyMultiLangProc(HttpServletRequest req, @RequestBody MultiLangVo multiLangVo, Locale locale) throws Exception{
		return multiLangService.modifyMultiLang(req, multiLangVo, locale);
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
	@RequestMapping(value = "/multiLang", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeReleaseProc(HttpServletRequest req, Locale locale, @RequestBody MultiLangVo MultiLangVo) throws Exception{
		return multiLangService.removeMultiLang(req, MultiLangVo, locale);
	}
}
