package com.alan.api.display.vo;

public class ApiDisplayTypeVo {

	private int displayTypeId;
	private String displayTypeCode;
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
