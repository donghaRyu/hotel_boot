package com.alan.cms.layout.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.constant.Constant;
import com.alan.cms.layout.dao.LayoutDao;
import com.alan.cms.layout.vo.LayoutVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.QuerystringPageing;

@Service
public class LayoutServiceImpl implements LayoutService {

	@Autowired
	LayoutDao layoutDao;


	@Autowired
	MessageSource messageSource;

	@Autowired
	CompanyDao companyDao;

	/**
	 * @author 김태경
	 * @desc 레이아웃 템플릿 리스트를 가져온다(페이징)
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getLayoutList(HttpServletRequest req, LayoutVo layoutVo, Locale locale) throws Exception {

		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		int currPage = 1;
		int pageRow = 25;
		String searchText = "";
		String typeCode = "";
		String useYn = "";
//		int companyTypeId = 0;

		if(layoutVo.getCurrPage() != 0) {
			currPage = layoutVo.getCurrPage();
		}
		if(layoutVo.getPageRow() != 0) {
			pageRow = layoutVo.getPageRow();
		}
		if(!StringUtils.isEmpty(layoutVo.getSearchText())) {
			searchText = layoutVo.getSearchText();
		}
		if(!StringUtils.isEmpty(layoutVo.getUseYn())) {
			useYn = layoutVo.getUseYn();
		}
//		if(!StringUtils.isEmpty(layoutVo.getCompanyTypeId())) {
//			companyTypeId = layoutVo.getCompanyTypeId();
//		}


		int total = layoutDao.selectLayoutListCount(layoutVo.setLang(locale.toString()));
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		layoutVo.setStart((int)paging.getLimit().get("start"));
		layoutVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("searchText", searchText);
		resultMap.put("typeCode",typeCode);
		resultMap.put("useYn",useYn);
//		resultMap.put("companyTypeId", companyTypeId);
//		resultMap.put("companyTypeList", companyDao.selectCompanyTypeList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		if(total == 0) {
			resultMap.put("layoutList", null);
		}else {
		}
		resultMap.put("layoutList", layoutDao.selectLayoutList(layoutVo.setLang(locale.toString())));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 레이아웃 1개의 정보를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getLayout(HttpServletRequest req, LayoutVo layoutVo) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("layout", layoutDao.selectLayout(layoutVo));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 레이아웃 템플릿 정보를 새로 추가 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> addLayout(HttpServletRequest req, LayoutVo layoutVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = layoutDao.insertLayout(layoutVo);

		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}

		// TODO Auto-generated method stub
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 레이아웃 템플릿 정보를 업데이트 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> updateLayout(HttpServletRequest req, LayoutVo layoutVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = layoutDao.updateLayout(layoutVo);

		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
		}

		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getLayoutByCode(HttpServletRequest req,LayoutVo layoutVo) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("data", layoutDao.selectLayoutByTemplateCode(layoutVo));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getLayoutTemplatePageType(HttpServletRequest req, LayoutVo layoutVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("data", layoutDao.selectLayoutIdListAll(layoutVo.setLang(locale.toString())));
		return resultMap;
	}

}
