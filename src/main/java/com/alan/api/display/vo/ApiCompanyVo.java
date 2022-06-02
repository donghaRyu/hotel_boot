package com.alan.api.display.vo;

public class ApiCompanyVo {
	private int companyId;
	private String companyName;
	public int getCompanyId() {
		return companyId;
	}
	public ApiCompanyVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public ApiCompanyVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
}
