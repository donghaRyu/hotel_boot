package com.alan.api.mobile.vo;

import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 모바일 메뉴 리소스 관련 Vo")
public class ApiMobileMenuVo {
	@Schema(description = "모바일 메뉴 아이디")
	private int mobileMenuId;
	@Schema(description = "업체 아이디")
	private int companyId;
	@Schema(description = "모바일 메뉴 이름")
	private String mobileMenuName;
	@Schema(description = "모바일 메뉴 순서")
	private int mobileMenuOrder;
	@Schema(description = "등록 일자")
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
