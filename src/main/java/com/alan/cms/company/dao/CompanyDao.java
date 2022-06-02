package com.alan.cms.company.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.company.vo.CompanyVo;

/**
 * @author 김태경
 * @return CompanyVo 또는 ArrayList<CompanyVo> 또는 업데이트 성공 실패 결과 리턴
 * @version 1.0
 * @description CompanyMapper.xml 에서 구현해야 하는 인터페이스
 */
public interface CompanyDao {
	public abstract int selectMaxCompanyOrder(CompanyVo companyVo) throws SQLException;
	public abstract int selectMaxGroupOrder() throws SQLException;
	public abstract int updateCompanyGroup(CompanyVo companyVo) throws SQLException;
	public abstract CompanyVo selectCompany(CompanyVo companyVo) throws SQLException;
	public abstract int insertCompany(CompanyVo companyVo) throws SQLException;
	public abstract int updateCompany(CompanyVo companyVo) throws SQLException;
	public abstract ArrayList<CompanyVo> selectCompanyList(CompanyVo companyVo) throws SQLException;
	public abstract int decreaseCompanyOrder(CompanyVo companyVo) throws SQLException;
	public abstract int decreaseGroupOrder(CompanyVo companyVo) throws SQLException;
	public abstract int increaseCompanyOrder(CompanyVo companyVo) throws SQLException;
	public abstract int increaseGroupOrder(CompanyVo companyVo) throws SQLException;
	public abstract int updateChildCompanyList(ArrayList<CompanyVo> companyVoList) throws SQLException;
	public abstract int updateUseYnCompanyList(ArrayList<CompanyVo> companyVoList) throws SQLException;
	public abstract int updateCompanyParent(CompanyVo companyVo) throws SQLException;
	public abstract CompanyVo selectCompanyGroupOrder(CompanyVo companyVo) throws SQLException;
	public abstract int selectCompanyDept(CompanyVo companyVo) throws SQLException;
	public abstract ArrayList<CompanyVo>selectCompanyIdList(CompanyVo companyVo) throws SQLException;
	public abstract ArrayList<CompanyVo> selectChildCompanyList(CompanyVo companyVo) throws SQLException;
	public abstract ArrayList<CompanyVo> selectParentCompanyIdList(CompanyVo companyVo) throws SQLException;
	public abstract ArrayList<Integer> selectGroupCompanyIdList(CompanyVo companyVo) throws SQLException;

}
