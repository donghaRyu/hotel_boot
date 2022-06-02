package com.alan.cms.release.vo;

import org.springframework.web.multipart.MultipartFile;

import com.alan.cms.common.vo.PageVo;

public class ReleaseVo extends PageVo{

	private int appReleaseId;
	private String appReleaseVersion;
	private String appReleaseFileRealPath;
	private String appReleaseFileType;
	private String appReleaseFileName;
	private String appReleaseFileSize;
	private String appReleaseForceFlag;
	private int companyId;
	private String account;
	private String companyName;
	private int appTypeId;
	private String appTypeName;
	private MultipartFile appReleaseFile;

	private String appTypeCode;

	public int getAppReleaseId() {
		return appReleaseId;
	}
	public ReleaseVo setAppReleaseId(int appReleaseId) {
		this.appReleaseId = appReleaseId;
		return this;
	}
	public String getAppReleaseVersion() {
		return appReleaseVersion;
	}
	public ReleaseVo setAppReleaseVersion(String appReleaseVersion) {
		this.appReleaseVersion = appReleaseVersion;
		return this;
	}
	public String getAppReleaseFileRealPath() {
		return appReleaseFileRealPath;
	}
	public ReleaseVo setAppReleaseFileRealPath(String appReleaseFileRealPath) {
		this.appReleaseFileRealPath = appReleaseFileRealPath;
		return this;
	}
	public String getAppReleaseFileType() {
		return appReleaseFileType;
	}
	public ReleaseVo setAppReleaseFileType(String appReleaseFileType) {
		this.appReleaseFileType = appReleaseFileType;
		return this;
	}
	public String getAppReleaseFileName() {
		return appReleaseFileName;
	}
	public ReleaseVo setAppReleaseFileName(String appReleaseFileName) {
		this.appReleaseFileName = appReleaseFileName;
		return this;
	}
	public String getAppReleaseFileSize() {
		return appReleaseFileSize;
	}
	public ReleaseVo setAppReleaseFileSize(String appReleaseFileSize) {
		this.appReleaseFileSize = appReleaseFileSize;
		return this;
	}
	public String getAppReleaseForceFlag() {
		return appReleaseForceFlag;
	}
	public ReleaseVo setAppReleaseForceFlag(String appReleaseForceFlag) {
		this.appReleaseForceFlag = appReleaseForceFlag;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public ReleaseVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getAccount() {
		return account;
	}
	public ReleaseVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public ReleaseVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public int getAppTypeId() {
		return appTypeId;
	}
	public ReleaseVo setAppTypeId(int appTypeId) {
		this.appTypeId = appTypeId;
		return this;
	}
	public String getAppTypeName() {
		return appTypeName;
	}
	public ReleaseVo setAppTypeName(String appTypeName) {
		this.appTypeName = appTypeName;
		return this;
	}
	public MultipartFile getAppReleaseFile() {
		return appReleaseFile;
	}
	public ReleaseVo setAppReleaseFile(MultipartFile appReleaseFile) {
		this.appReleaseFile = appReleaseFile;
		return this;
	}
	public String getAppTypeCode() {
		return appTypeCode;
	}
	public ReleaseVo setAppTypeCode(String appTypeCode) {
		this.appTypeCode = appTypeCode;
		return this;
	}

}
