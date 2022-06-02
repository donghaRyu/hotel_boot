package com.alan.cms.account.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import com.alan.cms.account.vo.AccountVo;

/**
 * @author 김태경
 * @return AccountVo 또는 ArrayList<AccountVo> 또는 업데이트 성공 실패 결과 리턴
 * @version 1.0
 * @description AccountMapper.xml 에서 구현해야 하는 인터페이스
 */
public interface AccountDao {
	public abstract int updateAccountLoginState(AccountVo accountVo) throws SQLException;
	public abstract AccountVo selectAccountByAccount(AccountVo AccountVo) throws SQLException;
	public abstract int selectAccountCountByAccount(HashMap<String,Object> paramMap) throws SQLException;
	public abstract int selectAccountListCount(AccountVo accountVo) throws SQLException;
	public abstract ArrayList<AccountVo> selectAccountList(AccountVo accountVo) throws SQLException;
	public abstract AccountVo selectAccountById(AccountVo accountVo) throws SQLException;
	public abstract int insertAccount(AccountVo accountVo) throws SQLException;
	public abstract int updateAccount(AccountVo accountVo) throws SQLException;
	public abstract int deleteAccount(AccountVo accountVo) throws SQLException;
	public abstract int updateAccountPassword(AccountVo accountVo) throws SQLException;
	public abstract ArrayList<AccountVo> selectAccountListAll() throws SQLException;
}
