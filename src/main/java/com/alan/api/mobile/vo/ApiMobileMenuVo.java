package com.alan.api.mobile.vo;

import java.util.Date;

public class ApiMobileMenuVo {
	private int mobileMenuId;
	private int companyId;
	private String mobileMenuName;
	private int mobileMenuOrder;
	private Date registerDate;

	public int getMobileMenuId() {
		return mobileMenuId;
	}
	public ApiMobileMenuVo setMobileMenuId(int mobileMenuId) {
		this.mobileMenuId = mobileMenuId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public ApiMobileMenuVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getMobileMenuName() {
		return mobileMenuName;
	}
	public ApiMobileMenuVo setMobileMenuName(String mobileMenuName) {
		this.mobileMenuName = mobileMenuName;
		return this;
	}
	public int getMobileMenuOrder() {
		return mobileMenuOrder;
	}
	public ApiMobileMenuVo setMobileMenuOrder(int mobileMenuOrder) {
		this.mobileMenuOrder = mobileMenuOrder;
		return this;
	}
	public Date getRegisterDate() {
		return registerDate;
	}
	public ApiMobileMenuVo setRegisterDate(Date registerDate) {
		this.registerDate = registerDate;
		return this;
	}


}
