package com.alan.cms.shopping.controller;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.service.CompanyServiceImpl;
import com.alan.cms.constant.Constant;
import com.alan.cms.room.vo.RoomVo;
import com.alan.cms.shopping.service.ShoppingService;
import com.alan.cms.shopping.service.ShoppingServiceImpl;
import com.alan.cms.shopping.vo.CategoryVo;
import com.alan.cms.shopping.vo.OrderDetailVo;
import com.alan.cms.shopping.vo.OrderVo;
import com.alan.cms.shopping.vo.ProductVo;


/**
 * @author 최승환
 * @Date : 2022. 5. 25. 
 * @작성자 : 최승환
 * @변경이력 : 신규
 */
@Controller
public class ShoppingController {
	
	private static final Logger logger = LoggerFactory.getLogger(ShoppingController.class);
	
	@Autowired
	ShoppingServiceImpl shoppingService;
	
	@Autowired
	CompanyServiceImpl companyService;
	
//	public ShoppingServiceImpl getshoppingService() {
//		return shoppingService;
//	}
	
	/**
	  * @Method Name : categorys
	  * @작성일 : 2022. 5. 25.
	  * @작성자 : 최승환
	  * @변경이력 : 신규 구현 완료
	  * @Method 설명 : 카테고리 리스트 가져오기
	  * @param req
	  * @param mav
	  * @param manageVo
	  * @param locale
	  */
	@RequestMapping(value = "/shopping/categorys", method = RequestMethod.GET)
	public ModelAndView categorys(HttpServletRequest req, ModelAndView mav, CategoryVo categoryVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			try {
				mav.addObject("data",shoppingService.getCategoryList(categoryVo, locale));
				mav.addObject("accountTypeId",accountVo.getAccountTypeId());
				mav.setViewName("/shopping/category");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}	
	
	/**
	  * @Method Name : addCategory
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 신규 구현 완료
	  * @Method 설명 : 카테고리 신규 등록 페이지
	  * @param req
	  * @param mav
	  * @param categoryVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value="/shopping/category", method = RequestMethod.GET)
	public ModelAndView addCategory(HttpServletRequest req, ModelAndView mav, CategoryVo categoryVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("company",companyService.getCompanyIdList(locale));
			mav.addObject("accountTypeId",accountVo.getAccountTypeId());
			mav.setViewName("/shopping/categoryModify");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}
	
	/**
	  * @Method Name : addCategoryProc
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 신규 구현 완료
	  * @Method 설명 : 카테고리 신규 등록 프로세스
	  * @param req
	  * @param categoryVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value = "/shopping/category", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addCategoryProc(HttpServletRequest req, @RequestBody CategoryVo categoryVo, Locale locale) throws Exception {
//		//Multi_lang을 위한 접두사 생성 작업
//		String[] naming = req.getRequestURI().split("/");
//		//naming[0]은 무조건 "" 스트링 이므로 제외 naming[1]부터 시작
//		String prefix = naming[1];
//		for(int i=2;i<naming.length;i++) {
//			prefix += "."+naming[i];
//		}
		return shoppingService.insertCategory(categoryVo, locale);
	}
	
	
	/**
	  * @Method Name : modifyCategory
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 카테고리 수정 페이지
	  * @param req
	  * @param mav
	  * @param locale
	  * @param categoryId
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value="/shopping/category/{categoryId}", method = RequestMethod.GET)
	public ModelAndView modifyCategory(HttpServletRequest req, ModelAndView mav, Locale locale, @PathVariable int categoryId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		CategoryVo categoryVo = new CategoryVo();
		categoryVo.setCategoryId(categoryId);
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			HashMap<String,Object> resultMap = shoppingService.getCategory(categoryVo, locale);
			if(resultMap.get("result").equals(Constant.XHR_REQUEST_FAIL)) {
				mav.setViewName("/error/404");
				return mav;
			}
			mav.addObject("data", resultMap);
			mav.addObject("company", companyService.getCompanyIdList(locale));
			mav.setViewName("/shopping/categoryModify");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}
	
	/**
	  * @Method Name : modifyCategoryProc
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 카테고리 수정 프로세스
	  * @param req
	  * @param categoryVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value="/shopping/category",method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyCategoryProc(HttpServletRequest req, @RequestBody CategoryVo categoryVo, Locale locale) throws Exception {
		
		return shoppingService.updateCategory(categoryVo, locale);
	}
	
	
	/**
	  * @Method Name : removeCategoryProc
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 카테고리 삭제 프로세스
	  * @param req
	  * @param categoryVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value="/shopping/category", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeCategoryProc(HttpServletRequest req, @RequestBody CategoryVo categoryVo, Locale locale) throws Exception {
		
		return shoppingService.removeCategory(categoryVo, locale);
	}
	
	/**
	  * @Method Name : removeCategoryListProc
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 카테고리 리스트 삭제 프로세스 (여러개 삭제)
	  * @param req
	  * @param categoryVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value="/shopping/categorys", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeCategorysProc(HttpServletRequest req, @RequestBody ArrayList<CategoryVo> categoryVoList, Locale locale) throws Exception {
		
		return shoppingService.removeCategoryList(categoryVoList, locale);
	}
	
	/**
	  * @Method Name : products
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 상품 리스트 가져오기
	  * @param req
	  * @param mav
	  * @param productVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value = "/shopping/products", method = RequestMethod.GET)
	public ModelAndView products(HttpServletRequest req, ModelAndView mav, ProductVo productVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data",shoppingService.getProductList(productVo, locale));
			mav.addObject("accountTypeId",accountVo.getAccountTypeId());
			mav.setViewName("/shopping/product");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}
	
	/**
	  * @Method Name : addProduct
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 상품 신규 등록 페이지
	  * @param req
	  * @param mav
	  * @param categoryVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value="/shopping/product", method = RequestMethod.GET)
	public ModelAndView addProduct(HttpServletRequest req, ModelAndView mav, ProductVo productVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("list",shoppingService.getCategoryList(productVo, locale));
			mav.setViewName("/shopping/productModify");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			productVo.setCompanyId(accountVo.getCompanyId());
			mav.addObject("company",accountVo.getCompanyId());
			mav.addObject("list",shoppingService.getProductCategoryInfoByCompanyId(productVo, locale));
			mav.setViewName("/shopping/productModify");
		}
		else {
			mav.setViewName("/error/404");
		}
		return mav;
	}
	
	/**
	  * @Method Name : addProductProc
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 상품 정보 신규 등록 프로세스
	  * @param req
	  * @param productVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value = "/shopping/product", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> addProductProc(HttpServletRequest req, @RequestBody ProductVo productVo, Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return shoppingService.insertProduct(productVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			productVo.setCompanyId(accountVo.getCompanyId());
			return shoppingService.insertProduct(productVo, locale);
		}else {
			return null;
		}
	}
	
	/**
	  * @Method Name : modifyProduct
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 상품 정보 수정 페이지
	  * @param req
	  * @param mav
	  * @param categoryVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value="/shopping/product/{productId}", method = RequestMethod.GET)
	public ModelAndView modifyProduct(HttpServletRequest req, ModelAndView mav, Locale locale, @PathVariable int productId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		ProductVo productVo = new ProductVo();
		productVo.setProductId(productId);
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			HashMap<String,Object> resultMap = shoppingService.getProduct(productVo, locale);
			if(resultMap.get("result").equals(Constant.XHR_REQUEST_FAIL)) {
				mav.setViewName("/error/404");
				return mav;
			}
			mav.addObject("data", resultMap);
			mav.addObject("list",shoppingService.getCategoryList(productVo, locale));
			mav.setViewName("/shopping/productModify");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}
	
	/**
	  * @Method Name : modifyProductProc
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 미구현
	  * @Method 설명 : 상품 정보 수정 프로세스
	  * @param req
	  * @param productVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value = "/shopping/product", method = RequestMethod.PUT)
	@ResponseBody
	public HashMap<String,Object> modifyProductProc(HttpServletRequest req, @RequestBody ProductVo productVo, Locale locale) throws Exception {
		
		return shoppingService.updateProduct(productVo, locale);
	}
	
	/**
	  * @Method Name : removeProductProc
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 상품 정보 삭제 프로세스
	  * @param req
	  * @param productVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value = "/shopping/product", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeProductProc(HttpServletRequest req, @RequestBody ProductVo productVo, Locale locale) throws Exception {
		
		return shoppingService.removeProduct(productVo, locale);
	}
	
	/**
	  * @Method Name : removeProductsProc
	  * @작성일 : 2022. 5. 26.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 상품 정보 리스트 삭제 프로세스 (여러개 삭제)
	  * @param req
	  * @param productVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value = "/shopping/products", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeProductsProc(HttpServletRequest req, @RequestBody ArrayList<ProductVo> productVoList, Locale locale) throws Exception {
		
		return shoppingService.removeProductList(productVoList, locale);
	}
	
	/**
	 * @작성일 : 2022. 6. 09.
	 * @author 최승환
	 * @변경이력 : 구현 완료
	 * @Method 설명 : 특정회사에 대한 카테고리 선택 정보를 조회 프로세스
	 * @param req
	 * @param locale
	 * @param productVo
	 * @return
	 * @throws Exception
	 */
	@Description(value = "특정회사에 대한 카테고리 선택 정보를 가져온다. ")
	@RequestMapping(value = "/shopping/product/categorys", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> productPositionProc(HttpServletRequest req, Locale locale, @RequestBody ProductVo productVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			try {
				return shoppingService.getProductCategoryInfoByCompanyId(productVo, locale);
			} catch (Exception e) {
				e.printStackTrace();
				return null;
			}
		}else {
			HashMap<String,Object> resultMap =  new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}
	
	/**
	  * @Method Name : orders
	  * @작성일 : 2022. 5. 30.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 주문 정보 리스트 가져오기
	  * @param req
	  * @param mav
	  * @param orderVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value = "/shopping/orders", method = RequestMethod.GET)
	public ModelAndView orders(HttpServletRequest req, ModelAndView mav, OrderVo orderVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data",shoppingService.getOrderList(orderVo, locale));
			mav.addObject("accountTypeId",accountVo.getAccountTypeId());
			mav.setViewName("/shopping/order");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	} 
	
	/**
	  * @Method Name : order
	  * @작성일 : 2022. 5. 30.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 주문 단건에 대한 세부 정보 조회
	  * @param req
	  * @param mav
	  * @param orderId
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@RequestMapping(value="/shopping/order/{orderId}", method = RequestMethod.GET)
	public ModelAndView order(HttpServletRequest req, ModelAndView mav, @PathVariable int orderId, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		OrderDetailVo orderDetailVo = new OrderDetailVo();
		orderDetailVo.setOrderId(orderId);
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", shoppingService.getOrderDetail(orderDetailVo, locale));
			mav.addObject("accountTypeId",accountVo.getAccountTypeId());
			mav.setViewName("/shopping/orderDetail");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}
	
	@RequestMapping(value="/shopping/order", method = RequestMethod.PATCH)
	@ResponseBody
	public HashMap<String,Object> updateOrderProc(HttpServletRequest req, @RequestBody OrderVo orderVo, Locale locale) throws Exception {
		
		return shoppingService.updateOrder(orderVo, locale);
	}
}
