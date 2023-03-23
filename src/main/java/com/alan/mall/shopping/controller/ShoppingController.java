package com.alan.mall.shopping.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.service.CompanyServiceImpl;
import com.alan.cms.constant.Constant;
import com.alan.mall.shopping.service.ShoppingServiceImpl;
import com.alan.mall.shopping.vo.CategoryVo;
import com.alan.mall.shopping.vo.OrderDetailVo;
import com.alan.mall.shopping.vo.OrderVo;
import com.alan.mall.shopping.vo.ProductVo;
import com.alan.spring.aop.annotations.CheckUser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Content;


/**
 * @author 최승환
 * @Date : 2022. 5. 25. 
 * @작성자 : 최승환
 * @변경이력 : 신규
 */
@Tag(name="쇼핑", description="쇼핑 관련 api")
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
	@Operation(summary = "카테고리 리스트 조회", description = "전체 카테고리 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/categorys", method = RequestMethod.GET)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public ModelAndView categorys(HttpServletRequest req, ModelAndView mav, CategoryVo categoryVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			categoryVo.setCompanyId(accountVo.getCompanyId());
		}
		mav.addObject("data",shoppingService.getCategoryList(categoryVo, locale));
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		mav.setViewName("/shopping/category");			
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
	@Operation(summary = "카테고리 신규 등록 페이지", description = "카테고리 신규 등록 페이지를 불러온다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/category", method = RequestMethod.GET)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public ModelAndView addCategory(HttpServletRequest req, ModelAndView mav, CategoryVo categoryVo, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		mav.addObject("lang",locale.getLanguage());
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		mav.addObject("company",companyService.getCompanyIdList(locale));
		mav.addObject("companyId",accountVo.getCompanyId());
		mav.setViewName("/shopping/categoryModify");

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
	@Operation(summary = "카테고리 신규 등록 프로세스", description = "신규 카테고리를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/category", method = RequestMethod.POST)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> addCategoryProc(HttpServletRequest req, 
			@Parameter(description="CategoryVo 객체", required=true)@RequestBody CategoryVo categoryVo, Locale locale) throws Exception {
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
	@Operation(summary = "카테고리 수정 페이지", description = "카테고리 수정 페이지를 불러온다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/category/{categoryId}", method = RequestMethod.GET)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public ModelAndView modifyCategory(HttpServletRequest req, ModelAndView mav, Locale locale, 
			@Parameter(description="카테고리 아이디", required=true)@PathVariable int categoryId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		CategoryVo categoryVo = new CategoryVo();
		categoryVo.setCategoryId(categoryId);
		mav.addObject("lang",locale.getLanguage());
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		HashMap<String,Object> resultMap = shoppingService.getCategory(categoryVo, locale);
		
		if(resultMap.get("result").equals(Constant.XHR_REQUEST_FAIL)) {
			mav.setViewName("/error/404");
			return mav;
		}
		
		mav.addObject("data", resultMap);
		mav.addObject("company", companyService.getCompanyIdList(locale));
		mav.setViewName("/shopping/categoryModify");
		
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
	@Operation(summary = "카테고리 수정 프로세스", description = "카테고리를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/category",method = RequestMethod.PUT)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> modifyCategoryProc(HttpServletRequest req, 
			@Parameter(description="CategoryVo 객체", required=true)@RequestBody CategoryVo categoryVo, Locale locale) throws Exception {
		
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
	@Operation(summary = "카테고리 삭제 프로세스", description = "단건 카테고리를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/category", method = RequestMethod.DELETE)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> removeCategoryProc(HttpServletRequest req, 
			@Parameter(description="CategoryVo 객체", required=true)@RequestBody CategoryVo categoryVo, Locale locale) throws Exception {
		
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
	@Operation(summary = "카테고리 리스트 삭제 프로세스 (여러개 삭제)", description = "다건 카테고리를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/categorys", method = RequestMethod.DELETE)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> removeCategorysProc(HttpServletRequest req, 
			@Parameter(description="CategoryVo List 객체", required=true)@RequestBody ArrayList<CategoryVo> categoryVoList, Locale locale) throws Exception {
		System.out.println("카테고리 삭제 진행!!!!!!!!!!!");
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
	@Operation(summary = "상품 리스트 조회", description = "전체 상품 리스트를 불러온다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/products", method = RequestMethod.GET)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public ModelAndView products(HttpServletRequest req, ModelAndView mav, ProductVo productVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			productVo.setCompanyId(accountVo.getCompanyId());
		}
		mav.addObject("data",shoppingService.getProductList(productVo, locale));
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		mav.setViewName("/shopping/product");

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
	@Operation(summary = "상품 신규 등록 페이지", description = "상품 신규 등록 페이지를 불러온다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/product", method = RequestMethod.GET)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public ModelAndView addProduct(HttpServletRequest req, ModelAndView mav, ProductVo productVo, Locale locale) throws Exception{
		HashMap<String,Object> map = new HashMap<>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		mav.addObject("lang",locale.getLanguage());
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("list",shoppingService.getCategoryList(productVo, locale));
			mav.setViewName("/shopping/productModify");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			productVo.setCompanyId(accountVo.getCompanyId());
			//초기 설계에 맞춰 view단에 전달하는 key값을 일치 시킬 수 없어 해당 값 따로 전달
			mav.addObject("companyId",accountVo.getCompanyId());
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
	@Operation(summary = "상품 정보 신규 등록 프로세스", description = "신규 상품 정보를 등록한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/product", method = RequestMethod.POST)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> addProductProc(HttpServletRequest req, 
			@Parameter(description="ProductVo 객체", required=true)@RequestBody ProductVo productVo, Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			productVo.setCompanyId(accountVo.getCompanyId());
		}
		return shoppingService.insertProduct(productVo, locale);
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
	@Operation(summary = "상품 정보 수정 페이지", description = "상품 정보 수정 페이지를 불러온다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/product/{productId}", method = RequestMethod.GET)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public ModelAndView modifyProduct(HttpServletRequest req, ModelAndView mav, Locale locale, 
			@Parameter(description="product 아이디",in=ParameterIn.PATH, required=true)@PathVariable int productId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		ProductVo productVo = new ProductVo();
		productVo.setProductId(productId);
		mav.addObject("lang",locale.getLanguage());
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		HashMap<String,Object> resultMap = shoppingService.getProduct(productVo, locale);
		if(resultMap.get("result").equals(Constant.XHR_REQUEST_FAIL)) {
			mav.setViewName("/error/404");
			return mav;
		}
		mav.addObject("data", resultMap);
		mav.addObject("list",shoppingService.getCategoryList(productVo, locale));
		mav.setViewName("/shopping/productModify");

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
	@Operation(summary = "상품 정보 수정 프로세스", description = "상품 정보를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/product", method = RequestMethod.PUT)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> modifyProductProc(HttpServletRequest req, 
			@Parameter(description="ProductVo 객체", required=true)@RequestBody ProductVo productVo, Locale locale) throws Exception {
		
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
	@Operation(summary = "상품 정보 삭제 프로세스", description = "단건 상품 정보를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/product", method = RequestMethod.DELETE)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> removeProductProc(HttpServletRequest req, 
			@Parameter(description="ProductVo 객체", required=true)@RequestBody ProductVo productVo, Locale locale) throws Exception {
		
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
	@Operation(summary = "상품 정보 리스트 삭제 프로세스 (여러개 삭제)", description = "다건 상품 정보를 삭제한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/products", method = RequestMethod.DELETE)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> removeProductsProc(HttpServletRequest req, 
			@Parameter(description="ProductVo List 객체", required=true)@RequestBody ArrayList<ProductVo> productVoList, Locale locale) throws Exception {
		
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
	@Operation(summary = "특정회사에 대한 카테고리 선택 정보를 조회 프로세스", description = "특정 회사의 상품 정보를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = ProductVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/product/categorys", method = RequestMethod.POST)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> productPositionProc(HttpServletRequest req, Locale locale, 
			@Parameter(description="ProductVo 객체", required=true)@RequestBody ProductVo productVo) throws Exception{
		
		return shoppingService.getProductCategoryInfoByCompanyId(productVo, locale);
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
	@Operation(summary = "주문 정보 리스트", description = "주문 정보 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/shopping/orders", method = RequestMethod.GET)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public ModelAndView orders(HttpServletRequest req, ModelAndView mav, OrderVo orderVo, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			orderVo.setCompanyId(accountVo.getCompanyId());
		}
		mav.addObject("data",shoppingService.getOrderList(orderVo, locale));
		mav.setViewName("/shopping/order");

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
	@Operation(summary = "주문 세부 정보 조회", description = "주문 세부 정보를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/order/{orderId}", method = RequestMethod.GET)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public ModelAndView order(HttpServletRequest req, ModelAndView mav, 
			@Parameter(description="주문 아이디", in=ParameterIn.PATH,required=true)@PathVariable int orderId, Locale locale ) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		OrderDetailVo orderDetailVo = new OrderDetailVo();
		orderDetailVo.setOrderId(orderId);
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		
		mav.addObject("data", shoppingService.getOrderDetail(orderDetailVo, locale));
		mav.addObject("accountTypeId",accountVo.getAccountTypeId());
		mav.setViewName("/shopping/orderDetail");

		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}
	
	/**
	  * @Method Name : updateOrderProc
	  * @작성일 : 2022. 6. 21.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 상품 수령 상태 수정 프로세스
	  * @param req
	  * @param orderVo
	  * @param locale
	  * @return
	  * @throws Exception
	  */
	@Operation(summary = "상품 수령 상태 수정 프로세스", description = "상품 수령 상태를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(schema = @Schema(implementation = CategoryVo.class))),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/shopping/order", method = RequestMethod.PATCH)
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@ResponseBody
	public HashMap<String,Object> updateOrderProc(HttpServletRequest req, 
			@Parameter(description="OrderVo 객체", required=true)@RequestBody OrderVo orderVo, Locale locale) throws Exception {
		
		return shoppingService.updateOrder(orderVo, locale);
	}
	
//	@RequestMapping(value="/shopping/test", method = RequestMethod.GET)
//	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
//	public ModelAndView test(HttpServletRequest req, ModelAndView mav, Locale locale ) throws Exception{
//		logger.info("user는 {}",req.getAttribute("user"));
//		AccountVo accountVo = (AccountVo)req.getAttribute("user");
//		mav.setViewName("shopping/test");
//
//	    return mav;
//
//	}	
}
