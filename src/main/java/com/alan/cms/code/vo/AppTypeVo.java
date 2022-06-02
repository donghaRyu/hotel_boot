package com.alan.cms.code.vo;

import com.alan.cms.common.vo.DefaultVo;

public class AppTypeVo extends DefaultVo{

	private int appTypeId;
	private int accountId;
	private String appTypeCode;
	private String appTypeName;
	private String appTypeNameDefault;
	private String appTypeNameKo;
	private String appTypeNameUs;
	private String appTypeNameCn;
	private String appTypeNameJp;
	private String lang;

	public int getAppTypeId() {
		return appTypeId;
	}
	public AppTypeVo setAppTypeId(int appTypeId) {
		this.appTypeId = appTypeId;
		return this;
	}
	public int getAccountId() {
		return accountId;
	}
	public AppTypeVo setAccountId(int accountId) {
		this.accountId = accountId;
		return this;
	}
	public String getAppTypeCode() {
		return appTypeCode;
	}
	public AppTypeVo setAppTypeCode(String appTypeCode) {
		this.appTypeCode = appTypeCode;
		return this;
	}
	public String getAppTypeName() {
		return appTypeName;
	}
	public void setAppTypeName(String appTypeName) {
		this.appTypeName = appTypeName;
	}
	public String getAppTypeNameDefault() {
		return appTypeNameDefault;
	}
	public AppTypeVo setAppTypeNameDefault(String appTypeNameDefault) {
		this.appTypeNameDefault = appTypeNameDefault;
		return this;
	}
	public String getAppTypeNameKo() {
		return appTypeNameKo;
	}
	public AppTypeVo setAppTypeNameKo(String appTypeNameKo) {
		this.appTypeNameKo = appTypeNameKo;
		return this;
	}
	public String getAppTypeNameUs() {
		return appTypeNameUs;
	}
	public AppTypeVo setAppTypeNameUs(String appTypeNameUs) {
		this.appTypeNameUs = appTypeNameUs;
		return this;
	}
	public String getAppTypeNameCn() {
		return appTypeNameCn;
	}
	public AppTypeVo setAppTypeNameCn(String appTypeNameCn) {
		this.appTypeNameCn = appTypeNameCn;
		return this;
	}
	public String getAppTypeNameJp() {
		return appTypeNameJp;
	}
	public AppTypeVo setAppTypeNameJp(String appTypeNameJp) {
		this.appTypeNameJp = appTypeNameJp;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public AppTypeVo setLang(String lang) {
		this.lang = lang;
		return this;
	}
}
