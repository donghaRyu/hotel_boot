package com.alan.api.auth.vo;

public class ApiAuthVo {
	private String id;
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
