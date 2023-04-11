package com.alan.api.display.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 디스플레이 관련 객체")
public class ApiDisplayTypeVo {

	@Schema(description = "디스플레이 타입 아이디")
	private int displayTypeId;
	@Schema(description = "디스플레이 타입 코드")
	private String displayTypeCode;
	@Schema(description = "디스플레이 타입 이름")
	private String displayTypeName;

	public int getDisplayTypeId() {
		return displayTypeId;
	}
	public ApiDisplayTypeVo setDisplayTypeId(int displayTypeId) {
		this.displayTypeId = displayTypeId;
		return this;
	}
	public String getDisplayTypeCode() {
		return displayTypeCode;
	}
	public ApiDisplayTypeVo setDisplayTypeCode(String displayTypeCode) {
		this.displayTypeCode = displayTypeCode;
		return this;
	}
	public String getDisplayTypeName() {
		return displayTypeName;
	}
	public ApiDisplayTypeVo setDisplayTypeName(String displayTypeName) {
		this.displayTypeName = displayTypeName;
		return this;
	}

}
