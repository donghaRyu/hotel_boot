package com.alan.mall.shopping.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.multiLang.service.MultiLangServiceImpl;
import com.alan.cms.room.vo.RoomVo;
import com.alan.mall.shopping.dao.ShoppingDao;
import com.alan.mall.shopping.vo.CategoryVo;
import com.alan.mall.shopping.vo.OrderDetailVo;
import com.alan.mall.shopping.vo.OrderVo;
import com.alan.mall.shopping.vo.ProductVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;

/**
 * @author 최승환
 * @Date : 2022. 6. 10. 
 * @변경이력 : 구현 완료 / 권한 관련 추가 필요
 */
@Service
@Configuration
public class ShoppingServiceImpl implements ShoppingService{

	private static final Logger logger = LoggerFactory.getLogger(ShoppingServiceImpl.class);
	
	@Autowired
	ShoppingDao shoppingDao;
	
	@Autowired
	CompanyDao companyDao;
	
	@Autowired
	MultiLangServiceImpl multiLangServiceImpl;
	
	@Autowired
	MessageSource messageSource;
	
	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : category 리스트 조회
	  */
	@Override
	public HashMap<String, Object> getCategoryList(CategoryVo categoryVo, Locale locale) throws Exception {
		
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		HashMap<String,Object> map = new HashMap<>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		int companyId = 0;
		String categoryName = "";
		if(categoryVo.getCurrPage() != 0) {
			currPage = categoryVo.getCurrPage();
			
		}
		if(categoryVo.getPageRow() != 0) {
			pageRow = categoryVo.getPageRow();
		}
		if(!StringUtils.isEmpty(categoryVo.getStartDate())) {
			startDate = categoryVo.getStartDate();
		}
		if(!StringUtils.isEmpty(categoryVo.getEndDate())) {
			endDate = categoryVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			categoryVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(categoryVo.getUseYn())) {
			useYn = categoryVo.getUseYn();
		}
		if(categoryVo.getCompanyId() != 0) {
			companyId = categoryVo.getCompanyId();
		}
		if(categoryVo.getCategoryName() != "") {
			categoryName = categoryVo.getCategoryName();
		}

		categoryVo.setLang(locale.getLanguage());
		
		
		int total = shoppingDao.selectCategoryListCount(categoryVo);
		
//		try {
//			total = shoppingDao.selectCategoryListCount(categoryVo);
//		} catch (Exception e) {
//			// TODO: handle exception
//			logger.info("error : {}",e);
//		}
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		categoryVo.setStart((int)paging.getLimit().get("start"));
		categoryVo.setEnd((int) paging.getLimit().get("end"));
		
		System.out.println(categoryVo.getStart());
		System.out.println(categoryVo.getEnd());

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("categoryName", categoryName);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("useYn",useYn);

		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		
		if(total == 0) {
			resultMap.put("categoryList", null);
		}else {
			resultMap.put("categoryList", shoppingDao.selectCategoryList(categoryVo));
		}
		return resultMap;
	}
	
	/**
	  * @작성일 : 2022. 6. 24.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 단건 category 조회
	  */
	@Override
	public HashMap<String, Object> getCategory(CategoryVo categoryVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		CategoryVo result = shoppingDao.selectCategory(categoryVo);
		if(StringUtils.isEmpty(result)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("category", result);
		return resultMap;
	}
	
	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 단건 category insert
	  */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> insertCategory(CategoryVo categoryVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		
		int result = 0;
		
		try {
			result = shoppingDao.insertCategory(categoryVo);
			if(result > 0) {	
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			}
		} catch (Exception e) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}
		return resultMap;
		
//		MultiLangVo multiLangVo = new MultiLangVo();
//		//multi_lang table에도 insert하기 위한 데이터 세팅
//		multiLangVo.setMultiLangCode(prefix + "."+categoryVo.getCategoryNameUs().replaceAll(" ", "."));
//		multiLangVo.setMultiLangDefault(categoryVo.getCategoryNameDefault());
//		multiLangVo.setMultiLangKo(categoryVo.getCategoryNameKo());
//		multiLangVo.setMultiLangUs(categoryVo.getCategoryNameUs());
//		multiLangVo.setMultiLangJp(categoryVo.getCategoryNameJp());
//		multiLangVo.setMultiLangCn(categoryVo.getCategoryNameCn());
//		multiLangVo.setMultiLangType("A");
//		multiLangVo.setUseYn(categoryVo.getUseYn());
//		
//		//categoryVo 에도 multiLangCode 세팅
//		categoryVo.setMultiLangCode(multiLangVo.getMultiLangCode());
//		
//		//참조된 키이기 때문에 먼저 insert 수행
//		resultMap = multiLangServiceImpl.addMultiLang(req, multiLangVo, locale);
//		
//		if(resultMap.get("result").equals(Constant.XHR_REQUEST_SUCCESS)) {
//			Logger.info("multi_lang 수행 완료");
//			try {
//				int result = shoppingDao.insertCategory(categoryVo);
//				if(result > 0) {
//				}else {
//					Logger.info("category insert 수행 에러");
//					//result 값이 1보다 작으면 insert 수행이 제대로 안된거기 때문에 에러 강제 throw
//					throw new Exception();
//				}
//			} catch (Exception e) {
//				Logger.info("에러 핸들링");
//				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
//			}
//		}else {
//			resultMap.put("result", resultMap.get("result"));
//			resultMap.put("msg", resultMap.get("msg"));
//		}
//		return resultMap;
	}

	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 단건 category update
	  */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateCategory(CategoryVo categoryVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();		
		int result = 0;
		
		try {
			result = shoppingDao.updateCategory(categoryVo);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			}
		} catch (Exception e) {
			// TODO: handle exception
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
		
		
		return resultMap;
	}

	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 단건 category 제거
	  */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeCategory(CategoryVo categoryVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = 0;
		
		try {
			result = shoppingDao.deleteCategory(categoryVo);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			}
		} catch (Exception e) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
		
		
		return resultMap;
	}

	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 다건 category 제거
	  */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeCategoryList(ArrayList<CategoryVo> categoryVoList, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = 0;
		
		try {
			result = shoppingDao.deleteCategoryList(categoryVoList);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			}
		} catch (Exception e) {
			logger.debug("{}->",e);
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
		
		
		return resultMap;
	}

	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : product 리스트 조회
	  */
	@Override
	public HashMap<String, Object> getProductList(ProductVo productVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		HashMap<String,Object> map = new HashMap<String,Object>();
		
		//카테고리 selectCategoryList DAO를 사용하기 위해 upcasting
		CategoryVo categoryVo = new CategoryVo();
		categoryVo = (CategoryVo)productVo;
				

		
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		int companyId = 0;
		int categoryId = 0;
		String productName = "";
		if(productVo.getCurrPage() != 0) {
			currPage = productVo.getCurrPage();
		}
		if(productVo.getPageRow() != 0) {
			pageRow = productVo.getPageRow();
		}
		if(!StringUtils.isEmpty(productVo.getStartDate())) {
			startDate = productVo.getStartDate();
		}
		if(!StringUtils.isEmpty(productVo.getEndDate())) {
			endDate = productVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			productVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(productVo.getUseYn())) {
			useYn = productVo.getUseYn();
		}
		if(productVo.getCompanyId() != 0) {
			companyId = productVo.getCompanyId();
		}
		if(productVo.getCategoryId() != 0) {
			categoryId = productVo.getCategoryId();
		}
		if(productVo.getProductName() != "") {
			productName = productVo.getProductName();
		}
		
		productVo.setLang(locale.getLanguage());

		int total = shoppingDao.selectProductListCount(productVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		productVo.setStart((int)paging.getLimit().get("start"));
		productVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("productName", productName);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("useYn",useYn);

		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		
		resultMap.put("categoryId", categoryId);
		resultMap.put("categoryList", shoppingDao.selectCategoryList(categoryVo));
		
		if(total == 0) {
			resultMap.put("productList", null);
		}else {
			logger.info("쿼리 실행 시작");
			resultMap.put("productList", shoppingDao.selectProductList(productVo));
			logger.info("쿼리 실행 끝");
			
		}
		return resultMap;
	}

	@Override
	public HashMap<String, Object> getProduct(ProductVo productVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ProductVo result = shoppingDao.selectProduct(productVo);
		if(StringUtils.isEmpty(result)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("product", result);
		return resultMap;
	}
	
	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 단건 product insert
	  */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> insertProduct(ProductVo productVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = 0;
		try {
			result = shoppingDao.insertProduct(productVo);
			if(result > 0) {	
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			}
		} catch (Exception e) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}
		
		return resultMap;
	}
	
	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 단건 product update
	  */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateProduct(ProductVo productVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = 0;

		try {
			result = shoppingDao.updateProduct(productVo);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));	
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			}
		} catch (Exception e) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
		
		
		return resultMap;
	}

	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 단건 product 제거
	  */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeProduct(ProductVo productVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = 0;
		
		try {
			result = shoppingDao.deleteProduct(productVo);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			}
		} catch (Exception e) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
		
		
		return resultMap;
	}

	/**
	  * @작성일 : 2022. 6. 10.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 다건 product 제거
	  */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeProductList(ArrayList<ProductVo> productVoList, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = shoppingDao.deleteProductList(productVoList);
		if(result > 0) {
			try {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			} catch (Exception e) {
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}
	
	/**
	  * @작성일 : 2022. 6. 9.
	  * @author : 최승환
	  * @변경이력 : 
	  * @Method 설명 : selectCategoryList와 유사한 비지니스로직인데 따로 둘 필요성이 있나. 책임분산 원칙을 적용해야하나. 상품쪽에서 사용하는 로직이므로 카테고리의 등록 날짜와는 무관
	  */
	@Override
	public HashMap<String, Object> getProductCategoryInfoByCompanyId(ProductVo productVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		HashMap<String,Object> map = new HashMap<String,Object>();
		CategoryVo categoryVo = productVo;
		//검색시 해당 카테고리 등록 날짜여부와 상관 없이 가져와야하므로 해당 data null 처리
		categoryVo.setStartDate(null);
		categoryVo.setEndDate(null);
		
		categoryVo.setLang(locale.getLanguage());

		resultMap.put("categoryList", shoppingDao.selectCategoryList(categoryVo));
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		return resultMap;
	}

	
	/**
	  * @작성일 : 2022. 5. 30.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 주문 정보 리스트 불러오기
	  */
	@Override
	public HashMap<String, Object> getOrderList(OrderVo orderVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		int companyId = 0;
		String roomName="",orderCode="",orderStatus="",orderPerson="",orderPhone="",receiptStatus = "";
		if(orderVo.getCurrPage() != 0) {
			currPage = orderVo.getCurrPage();
		}
		if(orderVo.getPageRow() != 0) {
			pageRow = orderVo.getPageRow();
		}
		if(!StringUtils.isEmpty(orderVo.getStartDate())) {
			startDate = orderVo.getStartDate();
		}
		if(!StringUtils.isEmpty(orderVo.getEndDate())) {
			endDate = orderVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			orderVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(orderVo.getUseYn())) {
			useYn = orderVo.getUseYn();
		}
		if(orderVo.getCompanyId() != 0) {
			companyId = orderVo.getCompanyId();
		}
		if(orderVo.getRoomName() != "") {
			roomName = orderVo.getRoomName();
		}
		if(orderVo.getOrderCode() != "") {
			orderCode = orderVo.getOrderCode();
		}
		if(orderVo.getOrderStatus() != "") {
			orderStatus = orderVo.getOrderStatus();
		}
		if(orderVo.getOrderPerson() != "") {
			orderPerson = orderVo.getOrderPerson();
		}
		if(orderVo.getOrderPhone() != "") {
			orderPhone = orderVo.getOrderPhone();
		}
		if(orderVo.getReceiptStatus() != "") {
			receiptStatus = orderVo.getReceiptStatus();
		}

		int total = shoppingDao.selectOrderListCount(orderVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		orderVo.setStart((int)paging.getLimit().get("start"));
		orderVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		
		resultMap.put("roomName", roomName);
		resultMap.put("orderCode", orderCode);
		resultMap.put("orderStatus", orderStatus);
		resultMap.put("orderPerson", orderPerson);
		resultMap.put("orderPhone", orderPhone);
		resultMap.put("receiptStatus", receiptStatus);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("useYn",useYn);

		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));

		if(total == 0) {
			resultMap.put("orderList", null);
		}else {
			resultMap.put("orderList", shoppingDao.selectOrderList(orderVo));
		}
		return resultMap;
	}

	/**
	  * @작성일 : 2022. 5. 30.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 주문 상세 정보 리스트 불러오기
	  */
	@Override
	public HashMap<String, Object> getOrderDetail(OrderDetailVo orderDetailVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		HashMap<String,Object> map = new HashMap<String,Object>();
		
		orderDetailVo.setLang(locale.getLanguage());
		int total = shoppingDao.selectOrderDetailListCount(orderDetailVo);

		resultMap.put("total",total);
		
		if(total == 0) {
			resultMap.put("orderDetailList", null);
		}else {
			resultMap.put("orderDetailList", shoppingDao.selectOrderDetailList(orderDetailVo));
		}
		return resultMap;
	}
	
	/**
	  * @작성일 : 2022. 6. 20.
	  * @author : 최승환
	  * @변경이력 : 구현 완료
	  * @Method 설명 : 주문정보 list 내에서 select box 변경시마다 해당 로직 호출 -> 향후 shoppingServiceImpl 내 try-catch문을 아래와 같이 변경해야함
	  */
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)	//error, checked exception, unchecked exception 전부 rollback 하기 위해
	@Override
	public HashMap<String, Object> updateOrder(OrderVo orderVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<>();
		int result = 0;
		try {
			result = shoppingDao.updateOrder(orderVo);
			if(result>0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			}	
		} catch (Exception e) {
			//globalRollbackOnParticipationFailure의 기본값이 true이기 때문에 어느곳에서라도 에러가 뜨면 전체 rollback이므로 해당 코드가 필요 없다고 생각.
			//TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		} 
		return resultMap;
	}

}
