package com.alan.cms.code.vo;

import com.alan.cms.common.vo.DefaultVo;

public class DisplayTypeVo extends DefaultVo {

	private int displayTypeId;
	private int accountId;
	private String displayTypeCode;
	private String displayTypeName;
	private String displayTypeNameDefault;
	private String displayTypeNameKo;
	private String displayTypeNameUs;
	private String displayTypeNameCn;
	private String displayTypeNameJp;
	private String lang;


	public int getDisplayTypeId() {
		return displayTypeId;
	}
	public DisplayTypeVo setDisplayTypeId(int displayTypeId) {
		this.displayTypeId = displayTypeId;
		return this;
	}
	public int getAccountId() {
		return accountId;
	}
	public DisplayTypeVo setAccountId(int accountId) {
		this.accountId = accountId;
		return this;
	}
	public String getDisplayTypeCode() {
		return displayTypeCode;
	}
	public DisplayTypeVo setDisplayTypeCode(String displayTypeCode) {
		this.displayTypeCode = displayTypeCode;
		return this;
	}
	public String getDisplayTypeName() {
		return displayTypeName;
	}
	public DisplayTypeVo setDisplayTypeName(String displayTypeName) {
		this.displayTypeName = displayTypeName;
		return this;
	}
	public String getDisplayTypeNameDefault() {
		return displayTypeNameDefault;
	}
	public DisplayTypeVo setDisplayTypeNameDefault(String displayTypeNameDefault) {
		this.displayTypeNameDefault = displayTypeNameDefault;
		return this;
	}
	public String getDisplayTypeNameKo() {
		return displayTypeNameKo;
	}
	public DisplayTypeVo setDisplayTypeNameKo(String displayTypeNameKo) {
		this.displayTypeNameKo = displayTypeNameKo;
		return this;
	}
	public String getDisplayTypeNameUs() {
		return displayTypeNameUs;
	}
	public DisplayTypeVo setDisplayTypeNameUs(String displayTypeNameUs) {
		this.displayTypeNameUs = displayTypeNameUs;
		return this;
	}
	public String getDisplayTypeNameCn() {
		return displayTypeNameCn;
	}
	public DisplayTypeVo setDisplayTypeNameCn(String displayTypeNameCn) {
		this.displayTypeNameCn = displayTypeNameCn;
		return this;
	}
	public String getDisplayTypeNameJp() {
		return displayTypeNameJp;
	}
	public DisplayTypeVo setDisplayTypeNameJp(String displayTypeNameJp) {
		this.displayTypeNameJp = displayTypeNameJp;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public DisplayTypeVo setLang(String lang) {
		this.lang = lang;
		return this;
	}
}
