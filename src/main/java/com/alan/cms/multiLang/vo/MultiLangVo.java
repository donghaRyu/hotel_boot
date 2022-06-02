package com.alan.cms.multiLang.vo;

import com.alan.cms.common.vo.PageVo;

public class MultiLangVo extends PageVo {
	private int multiLangId;
	private String multiLangCode;
	private String multiLangDefault;
	private String multiLangKo;
	private String multiLangUs;
	private String multiLangCn;
	private String multiLangJp;
	private String multiLangType;

	public int getMultiLangId() {
		return multiLangId;
	}
	public MultiLangVo setMultiLangId(int multiLangId) {
		this.multiLangId = multiLangId;
		return this;
	}
	public String getMultiLangCode() {
		return multiLangCode;
	}
	public MultiLangVo setMultiLangCode(String multiLangCode) {
		this.multiLangCode = multiLangCode;
		return this;
	}
	public String getMultiLangDefault() {
		return multiLangDefault;
	}
	public MultiLangVo setMultiLangDefault(String multiLangDefault) {
		this.multiLangDefault = multiLangDefault;
		return this;
	}
	public String getMultiLangKo() {
		return multiLangKo;
	}
	public MultiLangVo setMultiLangKo(String multiLangKo) {
		this.multiLangKo = multiLangKo;
		return this;
	}
	public String getMultiLangUs() {
		return multiLangUs;
	}
	public MultiLangVo setMultiLangUs(String multiLangUs) {
		this.multiLangUs = multiLangUs;
		return this;
	}
	public String getMultiLangCn() {
		return multiLangCn;
	}
	public MultiLangVo setMultiLangCn(String multiLangCn) {
		this.multiLangCn = multiLangCn;
		return this;
	}
	public String getMultiLangJp() {
		return multiLangJp;
	}
	public MultiLangVo setMultiLangJp(String multiLangJp) {
		this.multiLangJp = multiLangJp;
		return this;
	}
	public String getMultiLangType() {
		return multiLangType;
	}
	public MultiLangVo setMultiLangType(String multiLangType) {
		this.multiLangType = multiLangType;
		return this;
	}
}
