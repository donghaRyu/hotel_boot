package com.alan.cms.menu.controller;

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

import com.alan.cms.menu.service.MenuServiceImpl;
import com.alan.cms.menu.vo.MenuVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="메뉴", description="메뉴 관련 api")
@Controller
public class MenuController {

	private static final Logger logger = LoggerFactory.getLogger(MenuController.class);

	@Autowired
	MenuServiceImpl menuService;

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws ExceptiongetMenuList
	 * @desc 메뉴 관리 페이지로 이동
	 */
	@Operation(summary = "메뉴 관리 페이지", 
			description = "메뉴 관리 페이지로 이동한다")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/menus", method = RequestMethod.GET)
	public ModelAndView menus(HttpServletRequest req, Locale locale, ModelAndView mav, MenuVo menuVo) throws Exception{
		mav.addObject("data", menuService.getMenuList(req,menuVo,locale));
		mav.setViewName("/solution/menu");
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param menuVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 메뉴 수정 페이지로 이동
	 */
	@Operation(summary = "메뉴 수정 페이지", 
			description = "메뉴 수정 페이지로 이동한다")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/menu/{menuId}", method = RequestMethod.GET)
	public ModelAndView modifyMenu(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="메뉴 아이디", required=true)@PathVariable int menuId) throws Exception{
		mav.addObject("data", menuService.getModifyMenuInfo(req,new MenuVo().setMenuId(menuId),locale));
		mav.setViewName("/solution/menuModify");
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
	 * @param menuId
	 * @return
	 * @throws Exception
	 * @desc 메뉴 등록 페이지로 이동
	 */
	@Operation(summary = "메뉴 등록 페이지", 
			description = "메뉴 등록 페이지로 이동")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/menu", method = RequestMethod.GET)
	public ModelAndView addMenu(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		mav.addObject("data", menuService.getModifyMenuInfo(req,new MenuVo(),locale));
		mav.setViewName("/solution/menuModify");
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param menuVo
	 * @return
	 * @throws Exception
	 * @desc 메뉴를 등록한다.
	 */
	@Operation(summary = "메뉴 등록", 
			description = "메뉴를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/menu", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addMenuProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="MenuVo 객체", required=true)@RequestBody  MenuVo menuVo) throws Exception{
		return menuService.addMenu(req, menuVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param menuVo
	 * @return
	 * @throws Exception
	 * @desc 메뉴를 수정한다.
	 */
	@Operation(summary = "메뉴 수정", 
			description = "메뉴를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/menu", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> updateMenuProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="MenuVo 객체", required=true)@RequestBody  MenuVo menuVo) throws Exception{
		return menuService.updateMenu(req, menuVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 관리자 유형에 맞는 메뉴 리스트 가져오기 (sidebar.js)
	 */
	@Operation(summary = "관리자 유형에 맞는 메뉴 리스트 조회", 
			description = "관리자 유형에 맞는 메뉴 리스트 조회한다")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/menus/account", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> menusAccount(HttpServletRequest req, Locale locale) throws Exception{
		return menuService.getMenuListByAccountType(req,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 하위메뉴를 포함한 메뉴를 삭제한다.
	 */
	@Operation(summary = "하위메뉴를 포함한 메뉴를 삭제", 
			description = "하위메뉴를 포함한 메뉴를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/menu/{menuId}", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeMenuProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="Menu 아이디", required=true)@PathVariable int menuId) throws Exception{
		return menuService.removeMenu(req,new MenuVo().setMenuId(menuId),locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param menuId
	 * @return
	 * @throws Exception
	 * @desc 하위 메뉴 리스트를 가져온다.
	 */
	@Operation(summary = "하위 메뉴 리스트 조회", 
			description = "하위 메뉴 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/menu/children/{menuId}", method = RequestMethod.GET)
	@ResponseBody
	public HashMap<String,Object> getSubMenuList(HttpServletRequest req, Locale locale, 
			@Parameter(description="Menu 아이디", required=true)@PathVariable int menuId) throws Exception{
		return menuService.getSubMenuList(req,menuId,locale);
	}



}
