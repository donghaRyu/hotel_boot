package com.alan.util;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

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

public class RedisMessageListener implements MessageListener {


	@Autowired
	LogDao logDao;

	@Autowired
	AccountDao accountDao;

	@Autowired
	DisplayDao displayDao;

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	@Resource(name="redisTemplateDataBase0")
	private HashOperations<String, String, Object> hashOpsDataBase0;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	/**
	 * @author 김태경
	 * @desc redis 키 삭제 이벤트를 받아서 레디스 0번 디비에 ACCOUNT , DISPLAY 캐싱 테이터를 참조하여 로그를 쌓고 ACCOUNT, DISPLAY 상태를 변경하고 캐싱된 정보를 삭제한다.
	 */
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public void onMessage(Message message, byte[] pattern){
		try {
			//관리자 세션 타임 아웃
			Object o = hashOpsDataBase0.get(Constant.AUTH_TEMP, message.toString().split(Constant.AUTH)[1]);

			if(o instanceof AccountAuthVo) {

				AccountAuthVo accountAuthVo = (AccountAuthVo)o;
				AccountVo accountVo = (AccountVo)hashOpsDataBase2.get(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountAuthVo.getAccountId()));

				if(!StringUtils.isEmpty(accountVo) && accountVo.getServerIp().equals(Constant.serverUuid)){
					AccountLoginLogVo accountLoginLogVo = new AccountLoginLogVo();
					accountLoginLogVo.setAccountId(accountVo.getAccountId())
						.setLoginActionType(Constant.STATE_TYPE_SESSION_TIMEOUT)
						.setLoginDeviceType(accountVo.getLoginDeviceType())
						.setLoginIp(accountVo.getLoginIp())
						.setCompanyId(accountVo.getCompanyId())
						.setAccountTypeId(accountVo.getAccountTypeId())
						.setAccessToken(accountVo.getAccessToken())
						.setServerIp(accountVo.getServerIp());

					int result = logDao.insertAccountLoginLog(accountLoginLogVo);
					if(result > 0) {
						accountVo.setLoginDeviceType(null).setLoginIp(null).setLoginStatus(Constant.STATE_LOGOUT).setAccessToken(null).setServerIp(null);
						result = accountDao.updateAccountLoginState(accountVo);
						if(result > 0) {
							try {
								hashOpsDataBase0.delete(Constant.AUTH_TEMP, message.toString().split(Constant.AUTH)[1]);
								hashOpsDataBase2.put(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountVo.getAccountId()), accountVo);

							}catch (Exception e) {
								// TODO: handle exception
								e.printStackTrace();
								//강제 롤백
								TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							}
						}else {
							//강제 롤백
							TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						}
					}
				}
			}else if(o instanceof DisplayAuthVo) {

				DisplayAuthVo displayAuthVo = (DisplayAuthVo)o;
				DisplayVo displayVo = (DisplayVo)hashOpsDataBase2.get(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayAuthVo.getDisplayId()));

				if(!StringUtils.isEmpty(displayVo) && displayVo.getServerIp().equals(Constant.serverUuid)){

					DisplayLoginLogVo displayLoginLogVo = new DisplayLoginLogVo();
					displayLoginLogVo.setDisplayId(displayVo.getDisplayId())
					.setDisplayTypeId(displayVo.getDisplayTypeId())
					.setLoginActionType(Constant.STATE_TYPE_SESSION_TIMEOUT)
					.setAccessToken(displayVo.getAccessToken())
					.setCompanyId(displayVo.getCompanyId())
					.setLoginIp(displayVo.getIp())
					.setServerIp(displayVo.getServerIp());

					int result = logDao.insertDisplayLoginLog(displayLoginLogVo);

					if(result > 0) {
						displayVo.setIp(null).setLoginStatus(Constant.STATE_LOGOUT).setAccessToken(null).setServerIp(null);
						result = displayDao.updateDisplayLoginState(displayVo);
						if(result > 0) {
							try {
								hashOpsDataBase0.delete(Constant.AUTH_TEMP, message.toString().split(Constant.AUTH)[1]);
								hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayVo.getDisplayId()), displayVo);
							} catch (Exception e) {
								// TODO: handle exception
								e.printStackTrace();
								//강제 롤백
								TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							}
						}else {
							//강제 롤백
							TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						}
					}else {

					}
				}
			}
		}catch (Exception e) {
			e.printStackTrace();
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
		}
	}

}

