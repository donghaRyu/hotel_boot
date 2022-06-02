package com.alan.cms.company.vo;

import java.util.Date;

import com.alan.cms.common.vo.TreeVo;

/**
 * @author 김태경
 * @return none
 * @version 1.0
 * @description 회사정보 VO 객체
 */
public class CompanyVo extends TreeVo<CompanyVo>{

	private int 	companyId;
	private String 	companyName;
	private String 	companyAddress;
	private String 	companyAddressDetail;
	private String 	companyCeoName;
	private String 	companyZipCode;
	private String 	companyUserEmail;
	private String 	companyUserName;
	private String 	companyUserPhone;
	private String  companyBizNo;
	private String  companyFax;
	private String 	companyTel;
	private Date    contractDate;
	private Date	contractEndDate;
	private String  companyStatus;
	private int  	groupOrder;
	private int  	parentId;
	private int  	companyOrder;
	private int  	companyDept;
	private String  lang;

	private String  typeCode;
	private String  companyTypeName;
	private String iotUseYn;

	private String useYn;

	public int getCompanyId() {
		return companyId;
	}
	public CompanyVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public CompanyVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public String getCompanyAddress() {
		return companyAddress;
	}
	public CompanyVo setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
		return this;
	}
	public String getCompanyAddressDetail() {
		return companyAddressDetail;
	}
	public CompanyVo setCompanyAddressDetail(String companyAddressDetail) {
		this.companyAddressDetail = companyAddressDetail;
		return this;
	}
	public String getCompanyCeoName() {
		return companyCeoName;
	}
	public CompanyVo setCompanyCeoName(String companyCeoName) {
		this.companyCeoName = companyCeoName;
		return this;
	}
	public String getCompanyZipCode() {
		return companyZipCode;
	}
	public CompanyVo setCompanyZipCode(String companyZipCode) {
		this.companyZipCode = companyZipCode;
		return this;
	}
	public String getCompanyUserEmail() {
		return companyUserEmail;
	}
	public CompanyVo setCompanyUserEmail(String companyUserEmail) {
		this.companyUserEmail = companyUserEmail;
		return this;
	}
	public String getCompanyUserName() {
		return companyUserName;
	}
	public CompanyVo setCompanyUserName(String companyUserName) {
		this.companyUserName = companyUserName;
		return this;
	}
	public String getCompanyUserPhone() {
		return companyUserPhone;
	}
	public CompanyVo setCompanyUserPhone(String companyUserPhone) {
		this.companyUserPhone = companyUserPhone;
		return this;
	}
	public String getCompanyBizNo() {
		return companyBizNo;
	}
	public CompanyVo setCompanyBizNo(String companyBizNo) {
		this.companyBizNo = companyBizNo;
		return this;
	}
	public String getCompanyFax() {
		return companyFax;
	}
	public CompanyVo setCompanyFax(String companyFax) {
		this.companyFax = companyFax;
		return this;
	}
	public String getCompanyTel() {
		return companyTel;
	}
	public CompanyVo setCompanyTel(String companyTel) {
		this.companyTel = companyTel;
		return this;
	}
	public Date getContractDate() {
		return contractDate;
	}
	public CompanyVo setContractDate(Date contractDate) {
		this.contractDate = contractDate;
		return this;
	}
	public Date getContractEndDate() {
		return contractEndDate;
	}
	public CompanyVo setContractEndDate(Date contractEndDate) {
		this.contractEndDate = contractEndDate;
		return this;
	}
	public String getCompanyStatus() {
		return companyStatus;
	}
	public CompanyVo setCompanyStatus(String companyStatus) {
		this.companyStatus = companyStatus;
		return this;
	}
	public int getGroupOrder() {
		return groupOrder;
	}
	public CompanyVo setGroupOrder(int groupOrder) {
		this.groupOrder = groupOrder;
		return this;
	}
	public int getParentId() {
		return parentId;
	}
	public CompanyVo setParentId(int parentId) {
		this.parentId = parentId;
		return this;
	}
	public int getCompanyOrder() {
		return companyOrder;
	}
	public CompanyVo setCompanyOrder(int companyOrder) {
		this.companyOrder = companyOrder;
		return this;
	}
	public int getCompanyDept() {
		return companyDept;
	}
	public CompanyVo setCompanyDept(int companyDept) {
		this.companyDept = companyDept;
		return this;
	}
	public String getTypeCode() {
		return typeCode;
	}
	public CompanyVo setTypeCode(String typeCode) {
		this.typeCode = typeCode;
		return this;
	}
	public String getCompanyTypeName() {
		return companyTypeName;
	}
	public CompanyVo setCompanyTypeName(String companyTypeName) {
		this.companyTypeName = companyTypeName;
		return this;
	}
	public String getUseYn() {
		return useYn;
	}
	public CompanyVo setUseYn(String useYn) {
		this.useYn = useYn;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public CompanyVo setLang(String lang) {
		this.lang = lang;
		return this;
	}
	public String getIotUseYn() {
		return iotUseYn;
	}
	public CompanyVo setIotUseYn(String iotUseYn) {
		this.iotUseYn = iotUseYn;
		return this;
	}

}
