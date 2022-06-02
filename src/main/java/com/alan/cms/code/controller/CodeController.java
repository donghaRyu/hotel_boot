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
	@RequestMapping(value = "/codes", method = RequestMethod.GET)
	public ModelAndView codes(HttpServletRequest req, ModelAndView mav, RoomVo roomVo, Locale locale) throws Exception{
		mav.addObject("data", codeService.getCodeData(req,locale));
		mav.setViewName("/solution/code");
		return mav;
	}

	//accountType CRUD
	@RequestMapping(value = "/code/accountType", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyAccountTypeProc(HttpServletRequest req, @RequestBody AccountTypeVo  accountTypeVo, Locale locale) throws Exception{
		return codeService.modifyAccountType(req, accountTypeVo, locale);
	}

	@RequestMapping(value = "/code/accountType", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeAccountTypeProc(HttpServletRequest req, @RequestBody AccountTypeVo accountTypeVo, Locale locale) throws Exception{
		return codeService.removeAccountTypeCode(req, accountTypeVo, locale);
	}

	@RequestMapping(value = "/code/accountType", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addAccountTypeProc(HttpServletRequest req, @RequestBody AccountTypeVo accountTypeVo, Locale locale) throws Exception{
		return codeService.addAccountTypeCode(req, accountTypeVo, locale);
	}
	//accountType CRUD 끝



	//appType CRUD
	@RequestMapping(value = "/code/appType", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyAppTypeProc(HttpServletRequest req, @RequestBody AppTypeVo appTypeVo, Locale locale) throws Exception{
		return codeService.modifyAppType(req, appTypeVo, locale);
	}

	@RequestMapping(value = "/code/appType", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeAppTypeProc(HttpServletRequest req, @RequestBody AppTypeVo appTypeVo, Locale locale) throws Exception{
		return codeService.removeAppTypeCode(req, appTypeVo, locale);
	}

	@RequestMapping(value = "/code/appType", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addAppTypeProc(HttpServletRequest req, @RequestBody AppTypeVo appTypeVo, Locale locale) throws Exception{
		return codeService.addAppTypeCode(req, appTypeVo, locale);
	}
	//appType CRUD 끝

	//display type
	@RequestMapping(value = "/code/displayType", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyDisplayTypeProc(HttpServletRequest req, @RequestBody DisplayTypeVo displayTypeVo, Locale locale) throws Exception{
		return codeService.modifyDisplayType(req, displayTypeVo, locale);
	}

	@RequestMapping(value = "/code/displayType", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeDisplayTypeProc(HttpServletRequest req, @RequestBody DisplayTypeVo displayTypeVo, Locale locale) throws Exception{
		return codeService.removeDisplayTypeCode(req, displayTypeVo, locale);
	}

	@RequestMapping(value = "/code/displayType", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addDisplayTypeProc(HttpServletRequest req, @RequestBody DisplayTypeVo displayTypeVo, Locale locale) throws Exception{
		return codeService.addDisplayTypeCode(req, displayTypeVo, locale);
	}
	//display type 끝

	//resource type CRUD
	@RequestMapping(value = "/code/resourceType", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyResourceTypeProc(HttpServletRequest req, @RequestBody ResourceTypeVo resourceTypeVo, Locale locale) throws Exception{
		return codeService.modifyResourceType(req, resourceTypeVo, locale);
	}

	@RequestMapping(value = "/code/resourceType", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeResourceTypeProc(HttpServletRequest req, @RequestBody ResourceTypeVo resourceTypeVo, Locale locale) throws Exception{
		return codeService.removeResourceTypeCode(req, resourceTypeVo, locale);
	}

	@RequestMapping(value = "/code/resourceType", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addResourceTypeProc(HttpServletRequest req, @RequestBody ResourceTypeVo resourceTypeVo, Locale locale) throws Exception{
		return codeService.addResourceTypeCode(req, resourceTypeVo, locale);
	}
	//resource type CRUD 끝
}
