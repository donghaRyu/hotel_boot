package com.alan.cms.code.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.code.vo.AccountTypeVo;
import com.alan.cms.code.vo.AppTypeVo;
import com.alan.cms.code.vo.DisplayTypeVo;
import com.alan.cms.code.vo.ResourceTypeVo;
import com.alan.cms.constant.Constant;
import com.alan.spring.aop.annotations.CheckUser;

@Service
public class CodeServiceImpl implements CodeService {

	@Autowired
	CodeDao codeDao;


	@Autowired
	MessageSource messageSource;
	/**
	 * @author 김태경
	 * @desc 코드 관련 값들을 가져온다(가맹점 타입, 리소스 타입)
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getCodeData(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("accountTypeList", codeDao.selectAccountTypeListAll(new AccountTypeVo()));
		resultMap.put("appTypeList", codeDao.selectAppTypeListAll(new AppTypeVo()));
		resultMap.put("displayTypeList", codeDao.selectDisplayTypeListAll(new DisplayTypeVo()));
		resultMap.put("resourceTypeList", codeDao.selectResourceTypeListAll(new ResourceTypeVo()));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 코드 가져오기 시스템 전용
	 */
	@Override
	public HashMap<String, Object> getAccountTypeCodeList() throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("accountTypeList", codeDao.selectAccountTypeListAll((AccountTypeVo)new AccountTypeVo().setUseYn("Y")));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getAccountTypeCodeList(HttpServletRequest req, AccountTypeVo accountTypeVo,
			Locale locale) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> modifyAccountType(HttpServletRequest req, AccountTypeVo accountTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.updateAccountType(accountTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeAccountTypeCode(HttpServletRequest req, AccountTypeVo accountTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.deleteAccountType(accountTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> addAccountTypeCode(HttpServletRequest req, AccountTypeVo accountTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.insertAccountType(accountTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 코드 가져오기 시스템 전용
	 */
	@Override
	public HashMap<String, Object> getAppTypeCodeList() throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("accountTypeCodeList", codeDao.selectAppTypeListAll((AppTypeVo)new AppTypeVo().setUseYn("Y")));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getAppTypeCodeList(HttpServletRequest req, AppTypeVo appTypeVo, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> modifyAppType(HttpServletRequest req, AppTypeVo appTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.updateAppType(appTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeAppTypeCode(HttpServletRequest req, AppTypeVo appTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.deleteAppType(appTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> addAppTypeCode(HttpServletRequest req, AppTypeVo appTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.insertAppType(appTypeVo);

		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 코드 가져오기 시스템 전용
	 */
	@Override
	public HashMap<String, Object> getDisplayTypeCodeList() throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("accountTypeCodeList", codeDao.selectDisplayTypeListAll((DisplayTypeVo)new DisplayTypeVo().setUseYn("Y")));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getDisplayTypeCodeList(HttpServletRequest req, DisplayTypeVo displayTypeVo,
			Locale locale) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> modifyDisplayType(HttpServletRequest req, DisplayTypeVo displayTypeVo, Locale locale)
			throws Exception {

		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.updateDisplayType(displayTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeDisplayTypeCode(HttpServletRequest req, DisplayTypeVo displayTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.deleteDisplayType(displayTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> addDisplayTypeCode(HttpServletRequest req, DisplayTypeVo displayTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.insertDisplayType(displayTypeVo);

		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 코드 가져오기 시스템 전용
	 */
	@Override
	public HashMap<String, Object> getResourceTypeList() throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("accountTypeCodeList", codeDao.selectResourceTypeListAll((ResourceTypeVo)new ResourceTypeVo().setUseYn("Y")));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getResourceTypeList(HttpServletRequest req, ResourceTypeVo resourceTypeVo,
			Locale locale) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @author 김태경
	 * @desc 리소스 타입 정보를 수정한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> modifyResourceType(HttpServletRequest req, ResourceTypeVo resourceTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.updateResourceType(resourceTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 리소스 타입 정보를 삭제한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeResourceTypeCode(HttpServletRequest req, ResourceTypeVo resourceTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.deleteResourceType(resourceTypeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 리소스 타입정보를 등록한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> addResourceTypeCode(HttpServletRequest req, ResourceTypeVo resourceTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = codeDao.insertResourceType(resourceTypeVo);

		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}
}
