package com.alan.api.display.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 업체 관련 객체")
public class ApiCompanyVo {
	@Schema(description = "업체 아이디")
	private int companyId;
	@Schema(description = "업체 이름")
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
