package com.alan.api.auth.service;

import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import javax.annotation.Resource;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.api.auth.vo.ApiAuthVo;
import com.alan.api.common.RestResultVo;
import com.alan.api.display.vo.ApiRoomVo;
import com.alan.cms.account.dao.AccountDao;
import com.alan.cms.account.vo.AccountAuthVo;
import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.dao.DisplayDao;
import com.alan.cms.display.vo.DisplayAuthVo;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.log.dao.LogDao;
import com.alan.cms.log.vo.AccountLoginLogVo;
import com.alan.cms.log.vo.DisplayLoginLogVo;
import com.alan.cms.room.vo.RoomVo;
import com.alan.spring.aop.annotations.CheckRestRequestHeader;
import com.alan.util.RSASecureUtil2;
import com.alan.util.SHA512SecureUtil;
import com.alan.util.StringTool;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class ApiAuthServiceImpl implements ApiAuthService{

	@Autowired
	AccountDao accountDao;

	@Autowired
	DisplayDao displayDao;

	@Autowired
	MessageSource messageSource;

	@Autowired
	LogDao logDao;

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	@Resource(name="redisTemplateDataBase0")
	private HashOperations<String, String, Object> hashOpsDataBase0;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;


	/**
	 * @author 김태경
	 * @desc 공개키 발급 받기 ( 웹관리자, 메이드 탭 관리자, 객실 STB, 객실 TAB 공통)
	 */
	@Override
	public ResponseEntity<RestResultVo> selectPublicKey(HttpServletRequest req, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		RSASecureUtil2.destroyRsa(req);
		HashMap<String,Object> resultMap = RSASecureUtil2.initRsa(req);
		RestResultVo restResultVo = new RestResultVo();
		if(!StringUtils.isEmpty(resultMap)) {
			restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS).setData(resultMap);
		}else {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
		}
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@CheckRestRequestHeader( requireAccessToken = true, requireMultiLanguage = true)
	@Override
	public ResponseEntity<RestResultVo> authExtension(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	/**
	 * @author 김태경
	 * @desc 관리자 로그인 ( 웹 관리자, 메이드 탭 관리자 )
	 */
	@Override
	public ResponseEntity<RestResultVo> accountLogin(HttpServletRequest req, HttpServletResponse res, Locale locale, ApiAuthVo apiAuthVo)
			throws Exception {
		// TODO Auto-generated method stub

		//로큰으로 다국어 플래그 값을 받은경우
		if(!StringUtils.isEmpty(req.getHeader("lang"))) {
			locale = new Locale.Builder().setLanguage(req.getHeader("lang")).build();
		}

		RestResultVo restResultVo = new RestResultVo();

		if(StringUtils.isEmpty(apiAuthVo.getId())) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.wrongApproach", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		if(StringUtils.isEmpty(apiAuthVo.getPw())) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.wrongApproach", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		AccountVo accountVo = new AccountVo();

		//RSA 복호화
		accountVo.setAccount(RSASecureUtil2.decryptRsa(req,apiAuthVo.getId()));
		accountVo.setAccountPassword(SHA512SecureUtil.incryptSha512(RSASecureUtil2.decryptRsa(req,apiAuthVo.getPw()),Constant.SHA_512_SALT));

		AccountVo resultAccountVo = accountDao.selectAccountByAccount(accountVo);

		if(StringUtils.isEmpty(resultAccountVo)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg( messageSource.getMessage("login.unkownAccount", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		if(resultAccountVo.getUseYn().equals("N")) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("login.notAllowedAccount", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		//계정 비번 일치 확인
		if(!resultAccountVo.getAccountPassword().equals(accountVo.getAccountPassword())) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("login.confirmPassword", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		String accessToken = SHA512SecureUtil.generateAuthToken();

		//현재 계정의 다른 클라이언트 로그인 해제 로그
		if(!StringUtils.isEmpty(resultAccountVo.getAccessToken())) {
			AccountLoginLogVo accountLoginLogVo = new AccountLoginLogVo();
			accountLoginLogVo.setAccountId(resultAccountVo.getAccountId())
			.setLoginActionType(Constant.STATE_TYPE_SESSION_DUPLICATED)
			.setLoginDeviceType(resultAccountVo.getLoginDeviceType())
			.setLoginIp(resultAccountVo.getLoginIp())
			.setCompanyId(resultAccountVo.getCompanyId())
			.setAccountTypeId(resultAccountVo.getAccountTypeId())
			.setAccessToken(resultAccountVo.getAccessToken())
			.setServerIp(resultAccountVo.getServerIp());
			int insertLogoutResult = logDao.insertAccountLoginLog(accountLoginLogVo);

			//레디스 토큰 삭제
			if(insertLogoutResult > 0) {
				valueOpsDataBase0.getOperations().delete(Constant.AUTH + resultAccountVo.getAccessToken());
		    	hashOpsDataBase0.delete(Constant.AUTH_TEMP, resultAccountVo.getAccessToken());
			}else {
				//강제 롤백
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}
		}

		AccountLoginLogVo accountLoginLogVo = new AccountLoginLogVo();
		accountLoginLogVo.setAccountId(resultAccountVo.getAccountId())
		.setLoginActionType(Constant.STATE_TYPE_LOGIN)
		.setLoginDeviceType(StringTool.detectDevice(req))
		.setLoginIp(StringTool.getClientIp(req))
		.setCompanyId(resultAccountVo.getCompanyId())
		.setAccountTypeId(resultAccountVo.getAccountTypeId())
		.setAccessToken(accessToken)
		.setServerIp(Constant.serverUuid);

		int insertLoginResult = logDao.insertAccountLoginLog(accountLoginLogVo);

		if(insertLoginResult > 0) {
			resultAccountVo
				.setLoginDeviceType(StringTool.detectDevice(req))
				.setLoginIp(StringTool.getClientIp(req))
				.setLoginStatus(Constant.STATE_LOGIN)
				.setAccessToken(accessToken)
				.setServerIp(Constant.serverUuid);

			int updateAccountresult = accountDao.updateAccountLoginState(resultAccountVo);
			if(updateAccountresult == 0) {
				//강제 롤백
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}
		}else {
			//강제 롤백
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}


		try {
	    	Cookie cookie = new Cookie("accessToken",accessToken);
			cookie.setPath("/");
			cookie.setMaxAge(Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND);
			res.addCookie(cookie);
	    	//REDIS_AUTH_SESSION_TIMEOUT 분 이후 키 자동 삭제

			AccountAuthVo accountAuthVo = new AccountAuthVo();
			accountAuthVo.setAccountId(resultAccountVo.getAccountId());

	    	valueOpsDataBase0.set(Constant.AUTH + accessToken, accountAuthVo, Constant.REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND, TimeUnit.SECONDS);
	    	hashOpsDataBase0.put(Constant.AUTH_TEMP, accessToken, accountAuthVo);
	    	hashOpsDataBase2.put(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(resultAccountVo.getAccountId()), resultAccountVo);

	    	restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
			HashMap<String,Object> data = new HashMap<String,Object>();
			data.put("accountId",accountAuthVo.getAccountId());
			data.put("accessToken", accessToken);
			restResultVo.setData(data);
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);

		}catch(Exception e){
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

	}

	/**
	 * @author 김태경
	 * @desc 관리자 로그아웃  ( 웹 관리자, 테블릿 관리자 )
	 */
	@Override
	public ResponseEntity<RestResultVo> accountLogout(HttpServletRequest req,HttpServletResponse res, Locale locale) throws Exception {

		// 토큰으로 다국어 플래그 값 받았을경우
		if(!StringUtils.isEmpty(req.getHeader("lang"))) {
			locale = new Locale.Builder().setLanguage(req.getHeader("lang")).build();
		}

		RestResultVo restResultVo = new RestResultVo();

		String accessToken = "";

		//메이트 탭의 경우 header 에 accessToken 사용
		if(StringUtils.isEmpty(req.getHeader("accessToken"))) {
			Cookie [] cookies = req.getCookies();
			if(StringUtils.isEmpty(cookies)) {
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}
	    	breakPoint : for (Cookie cookie : cookies) {
	    	    if(cookie.getName().equals("accessToken")) {
	    	    	accessToken = cookie.getValue();
	    	    	break breakPoint;
	    	    }
	    	}

		}else {
			accessToken = req.getHeader("accessToken");
		}

		if(accessToken.equals("")) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		AccountAuthVo accountAuthVo = (AccountAuthVo)valueOpsDataBase0.get(Constant.AUTH + accessToken);
		AccountVo accountVo = (AccountVo)hashOpsDataBase2.get(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountAuthVo.getAccountId()));

		if(!StringUtils.isEmpty(accountVo)){
			AccountLoginLogVo accountLoginLogVo = new AccountLoginLogVo();
			accountLoginLogVo.setAccountId(accountVo.getAccountId())
				.setLoginActionType(Constant.STATE_TYPE_LOGOUT)
				.setLoginDeviceType(accountVo.getLoginDeviceType())
				.setLoginIp(accountVo.getLoginIp())
				.setCompanyId(accountVo.getCompanyId())
				.setAccountTypeId(accountVo.getAccountTypeId())
				.setAccessToken(accessToken)
				.setServerIp(accountVo.getServerIp());

			int result = logDao.insertAccountLoginLog(accountLoginLogVo);

			if(result > 0) {
				accountVo.setLoginDeviceType(null).setLoginIp(null).setLoginStatus("N").setAccessToken(null).setServerIp(null);
				int updateAccountresult = accountDao.updateAccountLoginState(accountVo);
				if(updateAccountresult == 0) {
					//강제 롤백
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
					restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
					return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
				}

			}else {
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}

			try {

				valueOpsDataBase0.getOperations().delete(Constant.AUTH + accessToken);
				hashOpsDataBase0.delete(Constant.AUTH_TEMP, accessToken);
				hashOpsDataBase2.put(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountVo.getAccountId()), accountVo);
				restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);

			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}
		}else {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 로그인
	 */
	@Override
	public ResponseEntity<RestResultVo> displayLogin(HttpServletRequest req, HttpServletResponse res, Locale locale,
			ApiAuthVo apiAuthVo) throws Exception {
		// TODO Auto-generated method stub

		RestResultVo restResultVo = new RestResultVo();
		if(StringUtils.isEmpty(req.getHeader("lang"))) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.wrongApproach", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		locale = new Locale.Builder().setLanguage(req.getHeader("lang")).build();


		if(StringUtils.isEmpty(apiAuthVo.getId())) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.wrongApproach", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		if(StringUtils.isEmpty(apiAuthVo.getPw())) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.wrongApproach", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		DisplayVo displayVo = new DisplayVo();

		try {
			displayVo.setAppKey(RSASecureUtil2.decryptRsa(req,apiAuthVo.getId()));
			//비밀번호는 이미 디스플레이 에서 로그인시 내부적으로 SHA512SecureUtil.incryptSha512 암호화를 이용해서 오기 때문에 별도의 복호화가 필요 없다.
			displayVo.setPw(RSASecureUtil2.decryptRsa(req,apiAuthVo.getPw()));

		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.wrongApproach", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		//RSA 복호화
		DisplayVo resultDisplayVo = displayDao.selectDisplayByAppKey(displayVo);

		if(StringUtils.isEmpty(resultDisplayVo)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("등록되지 않은 디스플레이 입니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		if(resultDisplayVo.getUseYn().equals("N")) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("사용이 중지된 디스플레이 입니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		//비번 일치 확인
		if(!resultDisplayVo.getPw().equals(displayVo.getPw())) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("등록된 비밀번호가 맞지 않습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		String accessToken = SHA512SecureUtil.generateAuthToken();

		//다른 display 가 로그인되어 있을때 기존 디스플레이 로그아웃 로그를 쌓고 토큰 삭제
		if(!StringUtils.isEmpty(resultDisplayVo.getAccessToken())) {
			DisplayLoginLogVo displayLoginLogVo = new DisplayLoginLogVo();
			displayLoginLogVo.setDisplayId(resultDisplayVo.getDisplayId())
			.setDisplayTypeId(resultDisplayVo.getDisplayTypeId())
			.setLoginActionType(Constant.STATE_TYPE_SESSION_DUPLICATED)
			.setAccessToken(resultDisplayVo.getAccessToken())
			.setCompanyId(resultDisplayVo.getCompanyId())
			.setLoginIp(resultDisplayVo.getIp())
			.setServerIp(resultDisplayVo.getServerIp());

			int insertLogoutResult = logDao.insertDisplayLoginLog(displayLoginLogVo);

			if(insertLogoutResult > 0) {
				valueOpsDataBase0.getOperations().delete(Constant.AUTH + resultDisplayVo.getAccessToken());
		    	hashOpsDataBase0.delete(Constant.AUTH_TEMP, resultDisplayVo.getAccessToken());
			}else {
				//강제 롤백
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}
		}

		DisplayLoginLogVo displayLoginLogVo = new DisplayLoginLogVo();
		displayLoginLogVo.setDisplayId(resultDisplayVo.getDisplayId())
		.setDisplayTypeId(resultDisplayVo.getDisplayTypeId())
		.setLoginActionType(Constant.STATE_TYPE_LOGIN)
		.setAccessToken(accessToken)
		.setCompanyId(resultDisplayVo.getCompanyId())
		.setLoginIp(StringTool.getClientIp(req))
		.setServerIp(Constant.serverUuid);

		int insertLoginResult = logDao.insertDisplayLoginLog(displayLoginLogVo);

		if(insertLoginResult > 0) {
			resultDisplayVo
				.setIp(StringTool.getClientIp(req))
				.setLoginStatus(Constant.STATE_LOGIN)
				.setAccessToken(accessToken)
				.setServerIp(Constant.serverUuid);

			int updateAccountresult = displayDao.updateDisplayLoginState(resultDisplayVo);
			if(updateAccountresult == 0) {
				//강제 롤백
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}
		}else {
			//강제 롤백
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}


		try {
	    	Cookie cookie = new Cookie("accessToken",accessToken);
			cookie.setPath("/");
			cookie.setMaxAge(Constant.REDIS_AUTH_DISPLAY_SESSION_TIMEOUT_SECOND);
			res.addCookie(cookie);

			DisplayAuthVo displayAuthVo = new DisplayAuthVo();
			displayAuthVo.setDisplayId(resultDisplayVo.getDisplayId());

	    	valueOpsDataBase0.set(Constant.AUTH + accessToken, displayAuthVo, Constant.REDIS_AUTH_DISPLAY_SESSION_TIMEOUT_SECOND, TimeUnit.SECONDS);
	    	hashOpsDataBase0.put(Constant.AUTH_TEMP, accessToken, displayAuthVo);
	    	hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(resultDisplayVo.getDisplayId()), resultDisplayVo);

	    	restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
			HashMap<String,Object> data = new HashMap<String,Object>();
			data.put("accessToken", accessToken);

			RoomVo roomVo = (RoomVo)hashOpsDataBase2.get(Constant.REDIS_ROOM_CACHE, String.valueOf(resultDisplayVo.getRoomId()));
			ModelMapper modelMapper = new ModelMapper();
			ApiRoomVo apiRoomVo = modelMapper.map(roomVo, ApiRoomVo.class);
			data.put("room", apiRoomVo);

			restResultVo.setData(data);
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);

		}catch(Exception e){
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 로그 아웃
	 */
	@Override
	public ResponseEntity<RestResultVo> displayLogout(HttpServletRequest req, HttpServletResponse res, Locale locale)
			throws Exception {
		RestResultVo restResultVo = new RestResultVo();
		if(StringUtils.isEmpty(req.getHeader("lang"))) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.wrongApproach", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		locale = new Locale.Builder().setLanguage(req.getHeader("lang")).build();

		String accessToken = req.getHeader("accessToken");

		DisplayAuthVo displayAuthVo = (DisplayAuthVo)valueOpsDataBase0.get(Constant.AUTH + accessToken);

		if(StringUtils.isEmpty(displayAuthVo)){
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		DisplayVo displayVo = displayDao.selectDisplayById(new DisplayVo().setDisplayId(displayAuthVo.getDisplayId()));

		if(!StringUtils.isEmpty(displayVo)){

			DisplayLoginLogVo displayLoginLogVo = new DisplayLoginLogVo();
			displayLoginLogVo.setDisplayId(displayVo.getDisplayId())
			.setDisplayTypeId(displayVo.getDisplayTypeId())
			.setLoginActionType(Constant.STATE_TYPE_LOGOUT)
			.setAccessToken(displayVo.getAccessToken())
			.setCompanyId(displayVo.getCompanyId())
			.setLoginIp(displayVo.getIp())
			.setServerIp(displayVo.getServerIp());

			int result = logDao.insertDisplayLoginLog(displayLoginLogVo);

			if(result > 0) {
				displayVo.setIp(null).setLoginStatus("N").setAccessToken(null).setServerIp(null);

				int updateDisplayresult = displayDao.updateDisplayLoginState(displayVo);
				if(updateDisplayresult == 0) {
					//강제 롤백
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
					restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
					return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
				}

			}else {
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}

			try {
				valueOpsDataBase0.getOperations().delete(Constant.AUTH + accessToken);
				hashOpsDataBase0.delete(Constant.AUTH_TEMP, accessToken);
				hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayVo.getDisplayId()) , displayVo);
				restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);

			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
				return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
			}
		}else {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.error", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}
	}

}
