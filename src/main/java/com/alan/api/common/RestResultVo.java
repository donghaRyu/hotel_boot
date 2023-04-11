package com.alan.api.common;

import java.util.HashMap;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "restapi 결과값")
public class RestResultVo {

	private String result;
	private String msg;
	private HashMap<String,Object> data;

	public String getResult() {
		return result;
	}
	public RestResultVo setResult(String result) {
		this.result = result;
		return this;
	}
	public String getMsg() {
		return msg;
	}
	public RestResultVo setMsg(String msg) {
		this.msg = msg;
		return this;
	}
	public HashMap<String, Object> getData() {
		return data;
	}
	public RestResultVo setData(HashMap<String, Object> data) {
		this.data = data;
		return this;
	}
}
