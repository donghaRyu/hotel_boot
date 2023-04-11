package com.alan.api.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 인증 관련 객체")
public class ApiAuthVo {
	@Schema(description = "아이디")
	private String id;
	@Schema(description = "패스워드")
	private String pw;
	public String getId() {
		return id;
	}
	public ApiAuthVo setId(String id) {
		this.id = id;
		return this;
	}
	public String getPw() {
		return pw;
	}
	public ApiAuthVo setPw(String pw) {
		this.pw = pw;
		return this;
	}
}
