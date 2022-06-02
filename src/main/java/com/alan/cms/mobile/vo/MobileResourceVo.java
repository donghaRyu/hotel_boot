package com.alan.cms.mobile.vo;

import org.springframework.web.multipart.MultipartFile;

import com.alan.cms.common.vo.PageVo;

public class MobileResourceVo extends PageVo {

	private int mobileResourceId;
	private String mobileResourceName;
	private String mobileResourceFileSize;
	private String mobileResourceFileType;
	private String mobileResourceNameOrigin;
	private String mobileResourceUrl;
	private String mobileResourceThumbUrl;
	private int mobileResourceOrder;
	private String mobileTitle;
	private String mobileTitleKo;
	private String mobileTitleUs;
	private String mobileTitleCn;
	private String mobileTitleJp;
	private String mobileDescription;
	private String mobileDescriptionKo;
	private String mobileDescriptionUs;
	private String mobileDescriptionCn;
	private String mobileDescriptionJp;
	private MultipartFile file;
	private int companyId;

	private int mobileMenuId;

	private int resourceCount;
	private String companyName;

	public int getMobileResourceId() {
		return mobileResourceId;
	}
	public MobileResourceVo setMobileResourceId(int mobileResourceId) {
		this.mobileResourceId = mobileResourceId;
		return this;
	}
	public String getMobileResourceName() {
		return mobileResourceName;
	}
	public MobileResourceVo setMobileResourceName(String mobileResourceName) {
		this.mobileResourceName = mobileResourceName;
		return this;
	}
	public String getMobileResourceFileSize() {
		return mobileResourceFileSize;
	}
	public MobileResourceVo setMobileResourceFileSize(String mobileResourceFileSize) {
		this.mobileResourceFileSize = mobileResourceFileSize;
		return this;
	}
	public String getMobileResourceFileType() {
		return mobileResourceFileType;
	}
	public MobileResourceVo setMobileResourceFileType(String mobileResourceFileType) {
		this.mobileResourceFileType = mobileResourceFileType;
		return this;
	}
	public String getMobileResourceNameOrigin() {
		return mobileResourceNameOrigin;
	}
	public MobileResourceVo setMobileResourceNameOrigin(String mobileResourceNameOrigin) {
		this.mobileResourceNameOrigin = mobileResourceNameOrigin;
		return this;
	}
	public String getMobileResourceUrl() {
		return mobileResourceUrl;
	}
	public MobileResourceVo setMobileResourceUrl(String mobileResourceUrl) {
		this.mobileResourceUrl = mobileResourceUrl;
		return this;
	}
	public String getMobileResourceThumbUrl() {
		return mobileResourceThumbUrl;
	}
	public MobileResourceVo setMobileResourceThumbUrl(String mobileResourceThumbUrl) {
		this.mobileResourceThumbUrl = mobileResourceThumbUrl;
		return this;
	}
	public int getMobileResourceOrder() {
		return mobileResourceOrder;
	}
	public MobileResourceVo setMobileResourceOrder(int mobileResourceOrder) {
		this.mobileResourceOrder = mobileResourceOrder;
		return this;
	}
	public String getMobileTitle() {
		return mobileTitle;
	}
	public MobileResourceVo setMobileTitle(String mobileTitle) {
		this.mobileTitle = mobileTitle;
		return this;
	}
	public String getMobileTitleKo() {
		return mobileTitleKo;
	}
	public MobileResourceVo setMobileTitleKo(String mobileTitleKo) {
		this.mobileTitleKo = mobileTitleKo;
		return this;
	}
	public String getMobileTitleUs() {
		return mobileTitleUs;
	}
	public MobileResourceVo setMobileTitleUs(String mobileTitleUs) {
		this.mobileTitleUs = mobileTitleUs;
		return this;
	}
	public String getMobileTitleCn() {
		return mobileTitleCn;
	}
	public MobileResourceVo setMobileTitleCn(String mobileTitleCn) {
		this.mobileTitleCn = mobileTitleCn;
		return this;
	}
	public String getMobileTitleJp() {
		return mobileTitleJp;
	}
	public MobileResourceVo setMobileTitleJp(String mobileTitleJp) {
		this.mobileTitleJp = mobileTitleJp;
		return this;
	}
	public String getMobileDescription() {
		return mobileDescription;
	}
	public MobileResourceVo setMobileDescription(String mobileDescription) {
		this.mobileDescription = mobileDescription;
		return this;
	}
	public String getMobileDescriptionKo() {
		return mobileDescriptionKo;
	}
	public MobileResourceVo setMobileDescriptionKo(String mobileDescriptionKo) {
		this.mobileDescriptionKo = mobileDescriptionKo;
		return this;
	}
	public String getMobileDescriptionUs() {
		return mobileDescriptionUs;
	}
	public MobileResourceVo setMobileDescriptionUs(String mobileDescriptionUs) {
		this.mobileDescriptionUs = mobileDescriptionUs;
		return this;
	}
	public String getMobileDescriptionCn() {
		return mobileDescriptionCn;
	}
	public MobileResourceVo setMobileDescriptionCn(String mobileDescriptionCn) {
		this.mobileDescriptionCn = mobileDescriptionCn;
		return this;
	}
	public String getMobileDescriptionJp() {
		return mobileDescriptionJp;
	}
	public MobileResourceVo setMobileDescriptionJp(String mobileDescriptionJp) {
		this.mobileDescriptionJp = mobileDescriptionJp;
		return this;
	}
	public int getMobileMenuId() {
		return mobileMenuId;
	}
	public MobileResourceVo setMobileMenuId(int mobileMenuId) {
		this.mobileMenuId = mobileMenuId;
		return this;
	}
	public int getResourceCount() {
		return resourceCount;
	}
	public MobileResourceVo setResourceCount(int resourceCount) {
		this.resourceCount = resourceCount;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public MobileResourceVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public MultipartFile getFile() {
		return file;
	}
	public MobileResourceVo setFile(MultipartFile file) {
		this.file = file;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public MobileResourceVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}

}
