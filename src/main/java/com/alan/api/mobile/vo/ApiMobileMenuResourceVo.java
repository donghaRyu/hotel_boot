package com.alan.api.mobile.vo;

import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 모바일 메뉴 리소스 관련 Vo")
public class ApiMobileMenuResourceVo {

	@Schema(description = "모바일 리소스 아이디")
	private int mobileResourceId;
	@Schema(description = "모바일 리소스 이름")
	private String mobileResourceName;
	@Schema(description = "모바일 리소스 파일 크기")
	private String mobileResourceFileSize;
	@Schema(description = "모바일 리소스 파일 타입")
	private String mobileResourceFileType;
	@Schema(description = "모바일 리소스 원본 이름")
	private String mobileResourceNameOrigin;
	@Schema(description = "모바일 리소스 url")
	private String mobileResourceUrl;
	@Schema(description = "모바일 리소스 thumb url")
	private String mobileResourceThumbUrl;
	@Schema(description = "모바일 순서")
	private int mobileResourceOrder;
	@Schema(description = "모바일 타이틀")
	private String mobileTitle;
	@Schema(description = "모바일 상세설명")
	private String mobileDescription;
	@Schema(description = "모바일 메뉴 아이디")
	private int mobileMenuId;
	@Schema(description = "업체 아이디")
	private int companyId;
	@Schema(description = "등록 일자")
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
