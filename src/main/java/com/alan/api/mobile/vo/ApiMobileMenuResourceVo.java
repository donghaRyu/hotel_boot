package com.alan.api.mobile.vo;

import java.util.Date;

public class ApiMobileMenuResourceVo {

	private int mobileResourceId;
	private String mobileResourceName;
	private String mobileResourceFileSize;
	private String mobileResourceFileType;
	private String mobileResourceNameOrigin;
	private String mobileResourceUrl;
	private String mobileResourceThumbUrl;
	private int mobileResourceOrder;
	private String mobileTitle;
	private String mobileDescription;
	private int mobileMenuId;
	private int companyId;
	private Date registerDate;

	public int getMobileResourceId() {
		return mobileResourceId;
	}
	public ApiMobileMenuResourceVo setMobileResourceId(int mobileResourceId) {
		this.mobileResourceId = mobileResourceId;
		return this;
	}
	public String getMobileResourceName() {
		return mobileResourceName;
	}
	public ApiMobileMenuResourceVo setMobileResourceName(String mobileResourceName) {
		this.mobileResourceName = mobileResourceName;
		return this;
	}
	public String getMobileResourceFileSize() {
		return mobileResourceFileSize;
	}
	public ApiMobileMenuResourceVo setMobileResourceFileSize(String mobileResourceFileSize) {
		this.mobileResourceFileSize = mobileResourceFileSize;
		return this;
	}
	public String getMobileResourceFileType() {
		return mobileResourceFileType;
	}
	public ApiMobileMenuResourceVo setMobileResourceFileType(String mobileResourceFileType) {
		this.mobileResourceFileType = mobileResourceFileType;
		return this;
	}
	public String getMobileResourceNameOrigin() {
		return mobileResourceNameOrigin;
	}
	public ApiMobileMenuResourceVo setMobileResourceNameOrigin(String mobileResourceNameOrigin) {
		this.mobileResourceNameOrigin = mobileResourceNameOrigin;
		return this;
	}
	public String getMobileResourceUrl() {
		return mobileResourceUrl;
	}
	public ApiMobileMenuResourceVo setMobileResourceUrl(String mobileResourceUrl) {
		this.mobileResourceUrl = mobileResourceUrl;
		return this;
	}
	public String getMobileResourceThumbUrl() {
		return mobileResourceThumbUrl;
	}
	public ApiMobileMenuResourceVo setMobileResourceThumbUrl(String mobileResourceThumbUrl) {
		this.mobileResourceThumbUrl = mobileResourceThumbUrl;
		return this;
	}
	public int getMobileResourceOrder() {
		return mobileResourceOrder;
	}
	public ApiMobileMenuResourceVo setMobileResourceOrder(int mobileResourceOrder) {
		this.mobileResourceOrder = mobileResourceOrder;
		return this;
	}
	public String getMobileTitle() {
		return mobileTitle;
	}
	public ApiMobileMenuResourceVo setMobileTitle(String mobileTitle) {
		this.mobileTitle = mobileTitle;
		return this;
	}
	public String getMobileDescription() {
		return mobileDescription;
	}
	public ApiMobileMenuResourceVo setMobileDescription(String mobileDescription) {
		this.mobileDescription = mobileDescription;
		return this;
	}
	public int getMobileMenuId() {
		return mobileMenuId;
	}
	public ApiMobileMenuResourceVo setMobileMenuId(int mobileMenuId) {
		this.mobileMenuId = mobileMenuId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public ApiMobileMenuResourceVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public Date getRegisterDate() {
		return registerDate;
	}
	public ApiMobileMenuResourceVo setRegisterDate(Date registerDate) {
		this.registerDate = registerDate;
		return this;
	}

}
