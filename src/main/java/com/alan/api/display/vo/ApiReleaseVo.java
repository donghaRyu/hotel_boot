package com.alan.api.display.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 배포 관련 객체")
public class ApiReleaseVo {

	@Schema(description = "앱 배포 아이디")
    private int appReleaseId;
	@Schema(description = "앱 배포 버전")
    private String appReleaseVersion;
	@Schema(description = "앱 배포 파일 이름")
    private String appReleaseFileName;
	@Schema(description = "앱 배포 force flag")
    private String appReleaseForceFlag;
	@Schema(description = "앱 타입 아이디")
    private int appTypeId;
	@Schema(description = "앱 타입 코드")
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
