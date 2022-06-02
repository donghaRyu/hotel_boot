package com.alan.cms.layout.controller;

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

import com.alan.cms.layout.service.LayoutServiceImpl;
import com.alan.cms.layout.vo.LayoutVo;

@Controller
public class LayoutController {


	private static final Logger logger = LoggerFactory.getLogger(LayoutController.class);

	@Autowired
	LayoutServiceImpl layoutService;

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param layoutVo
	 * @return
	 * @throws Exception
	 * @desc 레이 아웃 템플릿 리스트 페이지 이동
	 */
	@RequestMapping(value = "/layouts", method = RequestMethod.GET)
	public ModelAndView layouts(HttpServletRequest req, Locale locale, ModelAndView mav, LayoutVo layoutVo) throws Exception{
		mav.addObject("data", layoutService.getLayoutList(req, layoutVo, locale));
		mav.setViewName("/solution/layout");
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @param layoutTemplateId
	 * @return
	 * @throws Exception
	 * @desc 레이아웃 등록(수정) 페이지 이동
	 */
	@RequestMapping(value = "/layout/{layoutTemplateId}", method = RequestMethod.GET )
	public ModelAndView modifyLayout(HttpServletRequest req, Locale locale, ModelAndView mav, @PathVariable int layoutTemplateId) throws Exception{
		LayoutVo layoutVo = new LayoutVo();
		layoutVo.setLayoutTemplateId(layoutTemplateId);
		mav.addObject("data", layoutService.getLayout(req, layoutVo));
		mav.setViewName("/solution/layoutModify");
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
	 * @param layoutTemplateId
	 * @return
	 * @throws Exception
	 * @desc 레이아웃 등록 페이지 이동
	 */
	@RequestMapping(value = "/layout", method = RequestMethod.GET )
	public ModelAndView addLayout(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		mav.setViewName("/solution/layoutModify");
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
	 * @return
	 * @throws Exception
	 * @desc 레이아웃 정보를 새로 추가한다.
	 */
	@RequestMapping(value = "/layout", method = RequestMethod.POST )
	@ResponseBody
	public HashMap<String,Object> addLayoutProc(HttpServletRequest req, Locale locale,@RequestBody LayoutVo layoutVo) throws Exception{
		return layoutService.addLayout(req, layoutVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param mav
	 * @return
	 * @throws Exception
	 * @desc 레이아웃 정보를 업데이트 한다.
	 */
	@RequestMapping(value = "/layout", method = RequestMethod.PUT )
	@ResponseBody
	public HashMap<String,Object> modifyLayoutProc(HttpServletRequest req, Locale locale,@RequestBody LayoutVo layoutVo) throws Exception{
		return layoutService.updateLayout(req, layoutVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param layoutTemplateCode
	 * @return
	 * @throws Exception
	 * @desc 레이아웃 템플릿 페이지 타입에 따른 정보를 가져온다. (현재 미사용)
	 */
	@RequestMapping(value = "/layout/page/{layoutTemplatePageType}", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> layoutPageProc(HttpServletRequest req, Locale locale,@PathVariable String layoutTemplatePageType) throws Exception{
		return layoutService.getLayoutTemplatePageType(req,(LayoutVo) new LayoutVo().setLayoutTemplatePageType(layoutTemplatePageType).setUseYn("Y"), locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param layoutTemplateCode
	 * @return
	 * @throws Exception
	 * @desc 레이아웃 코드 값에 따른 레이아웃 정보를 가져온다.
	 */
	@RequestMapping(value = "/layout/code/{layoutTemplateCode}", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> layoutCodeProc(HttpServletRequest req, Locale locale,@PathVariable String layoutTemplateCode) throws Exception{
		return layoutService.getLayoutByCode(req,new LayoutVo().setLayoutTemplateCode(layoutTemplateCode));
	}
}
