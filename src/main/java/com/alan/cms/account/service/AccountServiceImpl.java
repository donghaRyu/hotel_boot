package com.alan.cms.account.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.cms.account.dao.AccountDao;
import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.code.vo.AccountTypeVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.log.dao.LogDao;
import com.alan.cms.log.vo.AccountLoginLogVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.spring.exception.MyBusinessException;
import com.alan.util.AES256SecureUtil;
import com.alan.util.QuerystringPageing;
import com.alan.util.RSASecureUtil2;
import com.alan.util.SHA512SecureUtil;
import com.alan.util.StringTool;

/**
 *
 * @author 김태경
 * @description 관리자 관련 기능 service
 */
@Service
public class AccountServiceImpl implements AccountService {

	private static final Logger logger = LoggerFactory.getLogger(AccountServiceImpl.class);
	
	@Autowired
	AccountDao accountDao;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	LogDao logDao;

	@Autowired
	CodeDao codeDao;

	@Autowired
	MessageSource messageSource;

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	@Resource(name="redisTemplateDataBase0")
	private HashOperations<String, String, Object> hashOpsDataBase0;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;


	/**
	 * @author 이형식 - > 김태경 (수정)
	 * @desc 로그인한 관리자 레벨 별 관리자 리스트를 가져온다. -> 관리자 레벨 삭제 그룹으로 관리 검색 조건별 관리자 리스트 조회
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getAccountListTms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();

		int currPage = 1;
		int pageRow = 25;

		int accountTypeId = 0;
		String startDate = "";
		String endDate = "";
		String searchText = "";
		String useYn = "";
		int companyId = 0;

		if(accountVo.getCurrPage() != 0) {
			currPage = accountVo.getCurrPage();
		}
		if(accountVo.getPageRow() != 0) {
			pageRow = accountVo.getPageRow();
		}
		if(accountVo.getAccountTypeId() != 0) {
			accountTypeId = accountVo.getAccountTypeId();
		}
		if(!StringUtils.isEmpty(accountVo.getStartDate())) {
			startDate = accountVo.getStartDate();
		}
		if(!StringUtils.isEmpty(accountVo.getEndDate())) {
			endDate = accountVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			accountVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(accountVo.getSearchText())) {
			searchText = accountVo.getSearchText();
		}
		if(!StringUtils.isEmpty(accountVo.getUseYn())) {
			useYn = accountVo.getUseYn();
		}

		if(accountVo.getCompanyId() != 0) {
			companyId = accountVo.getCompanyId();
		}

		int total = accountDao.selectAccountListCount(accountVo);

		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		accountVo.setStart((int)paging.getLimit().get("start"));
		accountVo.setEnd((int) paging.getLimit().get("end"));


		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("accountTypeId",accountTypeId);
		resultMap.put("startDate",startDate);
		resultMap.put("endDate",endDate);
		resultMap.put("searchText",searchText);
		resultMap.put("useYn", useYn);
		resultMap.put("companyId", companyId);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("accountTypeList", codeDao.selectAccountTypeList((AccountTypeVo)new AccountTypeVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));

		if(total == 0) {
			resultMap.put("accountList", null);
		}else {
			ArrayList<AccountVo> accountList = accountDao.selectAccountList(accountVo.setLang(locale.toString()));
			for (int i = 0; i < accountList.size(); i++) {
				accountList.get(i).setAccountTel(aes256SecureUtil.aesDecode((accountList.get(i).getAccountTel())));
				accountList.get(i).setAccountName(aes256SecureUtil.aesDecode((accountList.get(i).getAccountName())));
				accountList.get(i).setAccountEmail(aes256SecureUtil.aesDecode((accountList.get(i).getAccountEmail())));
			}
			resultMap.put("accountList",accountList);
		}
		return resultMap;
	}



	/**
	 * @author 이형식 - > 김태경 (수정)
	 * @desc 로그인한 관리자 레벨 별 관리자 리스트를 가져온다. -> 관리자 레벨 삭제 그룹으로 관리 검색 조건별 관리자 리스트 조회
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getAccountListCms(HttpServletRequest req, AccountVo accountVo,Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String searchText = "";
		String useYn = "";

		if(accountVo.getCurrPage() != 0) {
			currPage = accountVo.getCurrPage();
		}
		if(accountVo.getPageRow() != 0) {
			pageRow = accountVo.getPageRow();
		}
		if(!StringUtils.isEmpty(accountVo.getStartDate())) {
			startDate = accountVo.getStartDate();
		}
		if(!StringUtils.isEmpty(accountVo.getEndDate())) {
			endDate = accountVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			accountVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(accountVo.getSearchText())) {
			searchText = accountVo.getSearchText();
		}
		if(!StringUtils.isEmpty(accountVo.getUseYn())) {
			useYn = accountVo.getUseYn();
		}
		//회사 번호 넣기
		accountVo.setCompanyId(session.getCompanyId());

		int total = accountDao.selectAccountListCount(accountVo);

		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		accountVo.setStart((int)paging.getLimit().get("start"));
		accountVo.setEnd((int) paging.getLimit().get("end"));
		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate",startDate);
		resultMap.put("endDate",endDate);
		resultMap.put("searchText",searchText);
		resultMap.put("useYn", useYn);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		if(total == 0) {
			resultMap.put("accountList", null);
		}else {
			ArrayList<AccountVo> accountList = accountDao.selectAccountList(accountVo);
			AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();
			for (int i = 0; i < accountList.size(); i++) {
				accountList.get(i).setAccountTel(aes256SecureUtil.aesDecode((accountList.get(i).getAccountTel())));
				accountList.get(i).setAccountName(aes256SecureUtil.aesDecode((accountList.get(i).getAccountName())));
				accountList.get(i).setAccountEmail(aes256SecureUtil.aesDecode((accountList.get(i).getAccountEmail())));
			}
			resultMap.put("accountList",accountList);
		}
		return resultMap;
	}

	/**
	 * @author 이형식
	 * @desc 관리자 1건의 리소스 정보를 가져온다
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> selectAccountByIdTms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo target = accountDao.selectAccountById(accountVo.setLang(locale.toString()));
		if(StringUtils.isEmpty(target)) {
			resultMap.put("result",Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
//추가
		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();
		target.setAccountTel(aes256SecureUtil.aesDecode((target.getAccountTel())));
		target.setAccountName(aes256SecureUtil.aesDecode((target.getAccountName())));
		target.setAccountEmail(aes256SecureUtil.aesDecode((target.getAccountEmail())));

		resultMap.put("result",Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("account",target);
		resultMap.put("accountTypeList", codeDao.selectAccountTypeList((AccountTypeVo)new AccountTypeVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo()));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 관리자 1건의 리소스 정보를 가져온다 ()
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	public HashMap<String,Object> selectAccountByIdCms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//회사 체크
		AccountVo target = accountDao.selectAccountById(accountVo.setLang(locale.toString()));
		if( StringUtils.isEmpty(target) ||  session.getCompanyId() != target.getCompanyId()) {
			throw new MyBusinessException("",Constant.ERROR_404);
		}

		//추가
		AccountVo account = accountDao.selectAccountById(accountVo.setLang(locale.toString()).setCompanyId(session.getCompanyId()));
				AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();
				account.setAccountTel(aes256SecureUtil.aesDecode((target.getAccountTel())));
				account.setAccountName(aes256SecureUtil.aesDecode((target.getAccountName())));
				account.setAccountEmail(aes256SecureUtil.aesDecode((target.getAccountEmail())));

		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("account", account);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 관리자 타입 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getAccountTypeList(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("accountTypeList", codeDao.selectAccountTypeList((AccountTypeVo)new AccountTypeVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		return resultMap;
	}

	@Override
	public HashMap<String, Object> getAccountTypeList() throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("accountTypeList", codeDao.selectAccountTypeList((AccountTypeVo)new AccountTypeVo().setUseYn("Y")));
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		return resultMap;
	}

	public HashMap<String,Object> getAccountCompanyTypeList() throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		//resultMap.put("accountTypeList", accountDao.selectAccountTypeList((AccountTypeVo)new AccountTypeVo().setUseYn("Y")));
		return resultMap;
	}


	/**
	 * @author 이형식
	 * @desc 관리자 정보를 변경한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateAccountTms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {

		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		AccountVo session = (AccountVo)req.getAttribute("user");
		if(StringUtils.isEmpty(session)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountId())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountTypeId())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}else {
			//가맹점 회원일경우 회사 체크
			if(accountVo.getAccountTypeId() == 2 || accountVo.getAccountTypeId() == 3) {
				if(StringUtils.isEmpty(accountVo.getCompanyId())) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
					return resultMap;
				}
			}
		}

		if(StringUtils.isEmpty(accountVo.getAccountName())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountTel())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}
		if(StringUtils.isEmpty(accountVo.getAccountEmail())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccount())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}else {

			accountVo.setAccount(RSASecureUtil2.decryptRsa(req, accountVo.getAccount()));

			if(!Constant.getRegexMatchResultOfString(accountVo.getAccount(),Constant.ID_REGULAR_EXPRESSTION)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}

			HashMap<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("account", accountVo.getAccount());

			AccountVo param = new AccountVo();
			param.setAccountId(accountVo.getAccountId());
			param.setLang(locale.toString());

			AccountVo before =  accountDao.selectAccountById(param);

			String beforeAccount = before.getAccount();
			String nowAccount = accountVo.getAccount();
			if(!nowAccount.equals(beforeAccount)) {
				paramMap.put("beforeAccount", beforeAccount);
				int existstAccount = accountDao.selectAccountCountByAccount(paramMap);

				if(existstAccount > 0) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("code","ERROR001");
					resultMap.put("msg", messageSource.getMessage("accountWrite.existsAccount", null, locale));
					return resultMap;
				}
			}
		}

		String newPassword = null;
		String decRsaNewPassword = null;
		//값이 있을경우만 정규식 체크
		if(!StringUtils.isEmpty(accountVo.getNewPassword())) {
			newPassword = accountVo.getNewPassword();
			decRsaNewPassword = RSASecureUtil2.decryptRsa(req, newPassword);

			if(!Constant.getRegexMatchResultOfString(decRsaNewPassword,Constant.PW_REGULAR_EXPRESSTION)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}
		}

		String newPasswordCheck = null;
		String decRsaNewPasswordCheck = null;
		//값이 있을경우만 정규식 체크
		if(!StringUtils.isEmpty(accountVo.getNewPasswordCheck())) {
			newPasswordCheck = accountVo.getNewPasswordCheck();
			decRsaNewPasswordCheck = RSASecureUtil2.decryptRsa(req, newPasswordCheck);
			if(!Constant.getRegexMatchResultOfString(decRsaNewPasswordCheck,Constant.PW_REGULAR_EXPRESSTION)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}
		}

		if(StringUtils.isEmpty(accountVo.getUseYn())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(!StringUtils.isEmpty(newPassword)
				&& !StringUtils.isEmpty(decRsaNewPassword)
				&& !StringUtils.isEmpty(newPasswordCheck)
				&& !StringUtils.isEmpty(decRsaNewPasswordCheck)
				) {
			//비밀번호 확인과 비밀번호가 다를 경우
			if(!decRsaNewPassword.equals(decRsaNewPasswordCheck)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}
			//sha512 로 암호화
			newPassword = SHA512SecureUtil.incryptSha512(decRsaNewPassword, Constant.SHA_512_SALT);
			accountVo.setAccountPassword(newPassword);
		}
		//추가
		//이름, 전화번호, 이메일 암호화
		String normalAccountTel = "";
		String normalAccountName = "";
		String normalAccountEmail = accountVo.getAccountEmail();

		String frontEmail = "";
		String backEmail = "";
		String[] arr = normalAccountEmail.split("@");
		frontEmail = arr[0];
		backEmail = arr[1];
		normalAccountEmail = frontEmail + "@" + backEmail;

		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();

		normalAccountTel = aes256SecureUtil.aesEncode(accountVo.getAccountTel());
		normalAccountName = aes256SecureUtil.aesEncode(accountVo.getAccountName());
		normalAccountEmail = aes256SecureUtil.aesEncode(normalAccountEmail);
		accountVo.setAccountTel(normalAccountTel);
		accountVo.setAccountName (normalAccountName);
		accountVo.setAccountEmail (normalAccountEmail);

		//등록자 아이디 추가
		int result = accountDao.updateAccount(accountVo);

		if(result > 0) {
			try {
				AccountVo cache = accountDao.selectAccountById(accountVo);
				hashOpsDataBase2.put(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(cache.getAccountId()), cache);
				// 변경 성공
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
				return resultMap;
			}catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
				return resultMap;
			}
		//변경 내역 없음
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 이형식 -> 김태경  (수정)
	 * @desc 관리자 정보를 변경한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateAccountCms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {

		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		//가맹점 정보는 로그인한 가맹점 정보 등록


		if(StringUtils.isEmpty(accountVo.getAccountId())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		//회사 체크
		AccountVo target = accountDao.selectAccountById(accountVo.setLang(locale.toString()));
		if(session.getCompanyId() != target.getCompanyId()) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountName())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountTel())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}
		if(StringUtils.isEmpty(accountVo.getAccountEmail())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccount())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}else {

			accountVo.setAccount(RSASecureUtil2.decryptRsa(req, accountVo.getAccount()));

			if(!Constant.getRegexMatchResultOfString(accountVo.getAccount(),Constant.ID_REGULAR_EXPRESSTION)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}

			HashMap<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("account", accountVo.getAccount());
			AccountVo before =  accountDao.selectAccountById(accountVo.setLang(locale.toString()));
			String beforeAccount = before.getAccount();
			String nowAccount = accountVo.getAccount();
			if(!nowAccount.equals(beforeAccount)) {
				paramMap.put("beforeAccount", beforeAccount);
				int existstAccount = accountDao.selectAccountCountByAccount(paramMap);

				if(existstAccount > 0) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("code","ERROR001");
					resultMap.put("msg", messageSource.getMessage("accountWrite.existsAccount", null, locale));
					return resultMap;
				}
			}
		}

		String newPassword = null;
		String decRsaNewPassword = null;
		//값이 있을경우만 정규식 체크
		if(!StringUtils.isEmpty(accountVo.getNewPassword())) {
			newPassword = accountVo.getNewPassword();
			decRsaNewPassword = RSASecureUtil2.decryptRsa(req, newPassword);

			if(!Constant.getRegexMatchResultOfString(decRsaNewPassword,Constant.PW_REGULAR_EXPRESSTION)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}
		}

		String newPasswordCheck = null;
		String decRsaNewPasswordCheck = null;
		//값이 있을경우만 정규식 체크
		if(!StringUtils.isEmpty(accountVo.getNewPasswordCheck())) {
			newPasswordCheck = accountVo.getNewPasswordCheck();
			decRsaNewPasswordCheck = RSASecureUtil2.decryptRsa(req, newPasswordCheck);
			if(!Constant.getRegexMatchResultOfString(decRsaNewPasswordCheck,Constant.PW_REGULAR_EXPRESSTION)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}
		}

		if(StringUtils.isEmpty(accountVo.getUseYn())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(!StringUtils.isEmpty(newPassword)
				&& !StringUtils.isEmpty(decRsaNewPassword)
				&& !StringUtils.isEmpty(newPasswordCheck)
				&& !StringUtils.isEmpty(decRsaNewPasswordCheck)
				) {
			//비밀번호 확인과 비밀번호가 다를 경우
			if(!decRsaNewPassword.equals(decRsaNewPasswordCheck)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}
			//sha512 로 암호화
			newPassword = SHA512SecureUtil.incryptSha512(decRsaNewPassword, Constant.SHA_512_SALT);
			accountVo.setAccountPassword(newPassword);
		}

//추가
		//이름, 전화번호, 이메일 암호화
		String normalAccountTel = "";
		String normalAccountName = "";
		String normalAccountEmail = accountVo.getAccountEmail();

		String frontEmail = "";
		String backEmail = "";
		String[] arr = normalAccountEmail.split("@");
		frontEmail = arr[0];
		backEmail = arr[1];
		normalAccountEmail = frontEmail + "@" + backEmail;

		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();

		normalAccountTel = aes256SecureUtil.aesEncode(accountVo.getAccountTel());
		normalAccountName = aes256SecureUtil.aesEncode(accountVo.getAccountName());
		normalAccountEmail = aes256SecureUtil.aesEncode(normalAccountEmail);
		accountVo.setAccountTel(normalAccountTel);
		accountVo.setAccountName (normalAccountName);
		accountVo.setAccountEmail (normalAccountEmail);

		//등록자 아이디 추가
		int result = accountDao.updateAccount(accountVo);
		if(result > 0) {
			try {
				AccountVo cache = accountDao.selectAccountById(accountVo);
				hashOpsDataBase2.put(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(cache.getAccountId()), cache);
				// 변경 성공
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
				return resultMap;
			}catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
				return resultMap;
			}
		//변경 내역 없음
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 이형식
	 * @desc 관리자 정보를 등록 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addAccountTms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		if(accountVo.getAccountTypeId() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}else {
			//가맹점 회원일경우 회사 체크
			if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER || accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_HOSPITAL_USER) {
				if(accountVo.getCompanyId() == 0) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
					return resultMap;
				}

			}
		}

		if(StringUtils.isEmpty(accountVo.getAccountName())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountTel())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountEmail())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccount())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}else {

			accountVo.setAccount(RSASecureUtil2.decryptRsa(req, accountVo.getAccount()));

			if(!Constant.getRegexMatchResultOfString(accountVo.getAccount(),Constant.ID_REGULAR_EXPRESSTION)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}

			HashMap<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("account", accountVo.getAccount());
			int existstAccount = accountDao.selectAccountCountByAccount(paramMap);
			if(existstAccount > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("code","ERROR001");
				resultMap.put("msg", messageSource.getMessage("accountWrite.existsAccount", null, locale));
				return resultMap;
			}
		}

		if(StringUtils.isEmpty(accountVo.getNewPassword())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getNewPasswordCheck())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getUseYn())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		//등록자 아이디 추가
		String newPassword = accountVo.getNewPassword();
		String newPasswordCheck = accountVo.getNewPasswordCheck();
		//rsa 복호화한 순수 pw
		String decRsaNewPassword = RSASecureUtil2.decryptRsa(req, newPassword);
		String decRsaNewPasswordCheck = RSASecureUtil2.decryptRsa(req, newPasswordCheck);

		//비밀번호 확인과 비밀번호가 다를 경우
		if(!decRsaNewPassword.equals(decRsaNewPasswordCheck)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		//sha512 로 암호화
		newPassword = SHA512SecureUtil.incryptSha512(decRsaNewPassword, Constant.SHA_512_SALT);
		accountVo.setAccountPassword(newPassword);

//추가
		//이름, 전화번호 암호화
		String normalAccountTel = "";
		String normalAccountName = "";
		String normalAccountEmail = "";
		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();

		normalAccountTel = aes256SecureUtil.aesEncode(accountVo.getAccountTel());
		normalAccountName = aes256SecureUtil.aesEncode(accountVo.getAccountName());
		normalAccountEmail = aes256SecureUtil.aesEncode(accountVo.getAccountEmail());
		accountVo.setAccountTel(normalAccountTel);
		accountVo.setAccountName (normalAccountName);
		accountVo.setAccountEmail (normalAccountEmail);

		int result = accountDao.insertAccount(accountVo);
		if(result > 0) {
			try {
				AccountVo cache = accountDao.selectAccountById(accountVo);
				hashOpsDataBase2.put(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(cache.getAccountId()), cache);
				// 변경 성공
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
				return resultMap;
			}catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
			}
		//변경 내역 없음
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}

	}

	/**
	 * @author 이형식
	 * @desc 관리자 정보를 등록 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER,Constant.ACCOUNT_TYPE_HOSPITAL_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addAccountCms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//가맹점 회원 등록으로 설정 (호텔인지 병원인지에 따라 나뉨 22.06.13 추가)
		if(session.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			accountVo.setAccountTypeId(Constant.ACCOUNT_TYPE_COMPANY_USER);
		}else if (session.getAccountTypeId() == Constant.ACCOUNT_TYPE_HOSPITAL_USER) {
			accountVo.setAccountTypeId(Constant.ACCOUNT_TYPE_HOSPITAL_USER);
		}
		
		//현재 접속한 계정의 가맹점 정보 셋팅
		accountVo.setCompanyId(session.getCompanyId());
		if(StringUtils.isEmpty(session)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountName())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountTel())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccountEmail())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getAccount())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}else {

			accountVo.setAccount(RSASecureUtil2.decryptRsa(req, accountVo.getAccount()));

			if(!Constant.getRegexMatchResultOfString(accountVo.getAccount(),Constant.ID_REGULAR_EXPRESSTION)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
				return resultMap;
			}

			HashMap<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("account", accountVo.getAccount());
			int existstAccount = accountDao.selectAccountCountByAccount(paramMap);
			if(existstAccount > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("code","ERROR001");
				resultMap.put("msg", messageSource.getMessage("accountWrite.existsAccount", null, locale));
				return resultMap;
			}
		}

		if(StringUtils.isEmpty(accountVo.getNewPassword())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getNewPasswordCheck())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(accountVo.getUseYn())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		//등록자 아이디 추가
		String newPassword = accountVo.getNewPassword();
		String newPasswordCheck = accountVo.getNewPasswordCheck();
		//rsa 복호화한 순수 pw
		String decRsaNewPassword = RSASecureUtil2.decryptRsa(req, newPassword);
		String decRsaNewPasswordCheck = RSASecureUtil2.decryptRsa(req, newPasswordCheck);

		//비밀번호 확인과 비밀번호가 다를 경우
		if(!decRsaNewPassword.equals(decRsaNewPasswordCheck)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		//sha512 로 암호화
		newPassword = SHA512SecureUtil.incryptSha512(decRsaNewPassword, Constant.SHA_512_SALT);
		accountVo.setAccountPassword(newPassword);

		//추가
		//이름, 전화번호 암호화
		String normalAccountTel = "";
		String normalAccountName = "";
		String normalAccountEmail = "";
		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();

		normalAccountTel = aes256SecureUtil.aesEncode(accountVo.getAccountTel());
		normalAccountName = aes256SecureUtil.aesEncode(accountVo.getAccountName());
		normalAccountEmail = aes256SecureUtil.aesEncode(accountVo.getAccountEmail());
		accountVo.setAccountTel(normalAccountTel);
		accountVo.setAccountName (normalAccountName);
		accountVo.setAccountEmail (normalAccountEmail);

		int result = accountDao.insertAccount(accountVo);
		if(result > 0) {
			try {
				AccountVo cache = accountDao.selectAccountById(accountVo);
				hashOpsDataBase2.put(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(cache.getAccountId()), cache);
				// 변경 성공
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
				return resultMap;
			}catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
			}
		//변경 내역 없음
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 관리자 1건의 정보를 삭제한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeAccountTms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {

		AccountVo session = (AccountVo)req.getAttribute("user");

		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		if(StringUtils.isEmpty(session)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
		int result1 = accountDao.deleteAccount(accountVo);

		if(result1 > 0) {
			try {
				hashOpsDataBase2.delete(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountVo.getAccountId()));
				//삭제 성공
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
				return resultMap;
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}
		}else{
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}


	}

	/**
	 * @author 김태경
	 * @desc 관리자 1건의 정보를 삭제한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeAccountCms(HttpServletRequest req, AccountVo accountVo, Locale locale) throws Exception {

		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		//회사 체크
		AccountVo target = accountDao.selectAccountById(accountVo.setLang(locale.toString()));
		if(session.getCompanyId() != target.getCompanyId()) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

		int result1 = accountDao.deleteAccount(accountVo);

		if(result1 > 0) {
			try {
				hashOpsDataBase2.delete(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountVo.getAccountId()));
				//삭제 성공
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
				return resultMap;
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}
		}else{
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 이형식 -> 김태경(수정)
	 * @desc 로그인한 관리자 레벨 별 로그 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getLoginLogListTms(HttpServletRequest req, AccountLoginLogVo accountLoginLogVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		//기본한달
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");
		int accountTypeId = 0;
		int companyId = 0;

		if(accountLoginLogVo.getCurrPage() != 0) {
			currPage = accountLoginLogVo.getCurrPage();
		}
		if(accountLoginLogVo.getPageRow() != 0) {
			pageRow = accountLoginLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(accountLoginLogVo.getStartDate())) {
			startDate = accountLoginLogVo.getStartDate();
		}else {
			accountLoginLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(accountLoginLogVo.getEndDate())) {
			endDate = accountLoginLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			accountLoginLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			accountLoginLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(accountLoginLogVo.getAccountTypeId() != 0) {
			accountTypeId = accountLoginLogVo.getAccountTypeId();
		}

		if(accountLoginLogVo.getCompanyId() != 0) {
			companyId = accountLoginLogVo.getCompanyId();
		}
		//검색어

		int total = logDao.selectAccountLoginLogListCount(accountLoginLogVo);

		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		accountLoginLogVo.setStart((int)paging.getLimit().get("start"));
		accountLoginLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate",startDate);
		resultMap.put("endDate",endDate);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("accountTypeList", codeDao.selectAccountTypeList((AccountTypeVo)new AccountTypeVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo()));
		resultMap.put("accountTypeId", accountTypeId);
		resultMap.put("companyId", companyId);

		if(total == 0) {
			resultMap.put("logList", null);
		}else {
			AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();
			ArrayList<AccountLoginLogVo> logList = logDao.selectAccountLoginLogList(accountLoginLogVo);
			for (int i = 0; i < logList.size(); i++) {
				logList.get(i).setAccountName(aes256SecureUtil.aesDecode((logList.get(i).getAccountName())));
			}
			resultMap.put("logList",logList);
		}
		return resultMap;
	}

	/**
	 * @author 이형식
	 * @desc 로그인한 관리자 레벨 별 로그 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getLoginLogListCms(HttpServletRequest req, AccountLoginLogVo accountLoginLogVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int currPage = 1;
		int pageRow = 25;

		//기본한달
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");

		if(accountLoginLogVo.getCurrPage() != 0) {
			currPage = accountLoginLogVo.getCurrPage();
		}
		if(accountLoginLogVo.getPageRow() != 0) {
			pageRow = accountLoginLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(accountLoginLogVo.getStartDate())) {
			startDate = accountLoginLogVo.getStartDate();
		}else {
			accountLoginLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(accountLoginLogVo.getEndDate())) {
			endDate = accountLoginLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			accountLoginLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			accountLoginLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		//접속한 가맹점 정보 셋팅
		accountLoginLogVo.setCompanyId(session.getCompanyId());
		//검색어
		int total = logDao.selectAccountLoginLogListCount(accountLoginLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		accountLoginLogVo.setStart((int)paging.getLimit().get("start"));
		accountLoginLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate",startDate);
		resultMap.put("endDate",endDate);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		if(total == 0) {
			resultMap.put("logList", null);
		}else {
			AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();
			ArrayList<AccountLoginLogVo> logList = logDao.selectAccountLoginLogList((AccountLoginLogVo)accountLoginLogVo.setLang(locale.toString()));
			for (int i = 0; i < logList.size(); i++) {
				logList.get(i).setAccountName(aes256SecureUtil.aesDecode((logList.get(i).getAccountName())));
			}
			resultMap.put("logList",logList);
		}
		return resultMap;
	}

	@Override
	public ArrayList<AccountVo> getAccountListAll() throws Exception {
		// TODO Auto-generated method stub
		return accountDao.selectAccountListAll();
	}


	/**
	 * @author 김태경
	 * @throws Exception
	 * @desc 객실 정보 캐시 업데이트
	 */
	public void displayCacheUpdate() throws Exception {
		 ArrayList<AccountVo> accountCacheList = this.getAccountListAll();
		 if(!StringUtils.isEmpty(accountCacheList) && accountCacheList.size() > 0) {
			 for(AccountVo vo : accountCacheList) {
				 hashOpsDataBase2.put(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(vo.getAccountId()), vo);
			 }
		 }
	}
}
