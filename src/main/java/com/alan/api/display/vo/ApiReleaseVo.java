package com.alan.api.display.vo;

public class ApiReleaseVo {

    private int appReleaseId;
    private String appReleaseVersion;
    private String appReleaseFileName;
    private String appReleaseForceFlag;
    private int appTypeId;
    private String appTypeCode;

	public int getAppReleaseId() {
		return appReleaseId;
	}
	public ApiReleaseVo setAppReleaseId(int appReleaseId) {
		this.appReleaseId = appReleaseId;
		return this;
	}
	public String getAppReleaseVersion() {
		return appReleaseVersion;
	}
	public ApiReleaseVo setAppReleaseVersion(String appReleaseVersion) {
		this.appReleaseVersion = appReleaseVersion;
		return this;
	}
	public String getAppReleaseFileName() {
		return appReleaseFileName;
	}
	public ApiReleaseVo setAppReleaseFileName(String appReleaseFileName) {
		this.appReleaseFileName = appReleaseFileName;
		return this;
	}
	public String getAppReleaseForceFlag() {
		return appReleaseForceFlag;
	}
	public ApiReleaseVo setAppReleaseForceFlag(String appReleaseForceFlag) {
		this.appReleaseForceFlag = appReleaseForceFlag;
		return this;
	}
	public int getAppTypeId() {
		return appTypeId;
	}
	public ApiReleaseVo setAppTypeId(int appTypeId) {
		this.appTypeId = appTypeId;
		return this;
	}
	public String getAppTypeCode() {
		return appTypeCode;
	}
	public ApiReleaseVo setAppTypeCode(String appTypeCode) {
		this.appTypeCode = appTypeCode;
		return this;
	}
}
