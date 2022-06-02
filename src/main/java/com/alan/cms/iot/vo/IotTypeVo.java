package com.alan.cms.iot.vo;

import com.alan.cms.common.vo.PageVo;

public class IotTypeVo extends PageVo {
	private int iotTypeId;
	private String iotTypeCode;
	private String iotTypeAttrCode;
	private int companyId;
	private String iotTypeNameDefault;
	private String iotTypeNameKo;
	private String iotTypeNameUs;
	private String iotTypeNameCn;
	private String iotTypeNameJp;
	private int iotTypeAttrId;
	private int defaultValue;

	public int getIotTypeId() {
		return iotTypeId;
	}
	public IotTypeVo setIotTypeId(int iotTypeId) {
		this.iotTypeId = iotTypeId;
		return this;
	}
	public String getIotTypeCode() {
		return iotTypeCode;
	}
	public IotTypeVo setIotTypeCode(String iotTypeCode) {
		this.iotTypeCode = iotTypeCode;
		return this;
	}
	public String getIotTypeAttrCode() {
		return iotTypeAttrCode;
	}
	public IotTypeVo setIotTypeAttrCode(String iotTypeAttrCode) {
		this.iotTypeAttrCode = iotTypeAttrCode;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public IotTypeVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getIotTypeNameDefault() {
		return iotTypeNameDefault;
	}
	public IotTypeVo setIotTypeNameDefault(String iotTypeNameDefault) {
		this.iotTypeNameDefault = iotTypeNameDefault;
		return this;
	}
	public String getIotTypeNameKo() {
		return iotTypeNameKo;
	}
	public IotTypeVo setIotTypeNameKo(String iotTypeNameKo) {
		this.iotTypeNameKo = iotTypeNameKo;
		return this;
	}
	public String getIotTypeNameUs() {
		return iotTypeNameUs;
	}
	public IotTypeVo setIotTypeNameUs(String iotTypeNameUs) {
		this.iotTypeNameUs = iotTypeNameUs;
		return this;
	}
	public String getIotTypeNameCn() {
		return iotTypeNameCn;
	}
	public IotTypeVo setIotTypeNameCn(String iotTypeNameCn) {
		this.iotTypeNameCn = iotTypeNameCn;
		return this;
	}
	public String getIotTypeNameJp() {
		return iotTypeNameJp;
	}
	public IotTypeVo setIotTypeNameJp(String iotTypeNameJp) {
		this.iotTypeNameJp = iotTypeNameJp;
		return this;
	}
	public int getIotTypeAttrId() {
		return iotTypeAttrId;
	}
	public IotTypeVo setIotTypeAttrId(int iotTypeAttrId) {
		this.iotTypeAttrId = iotTypeAttrId;
		return this;
	}
	public int getDefaultValue() {
		return defaultValue;
	}
	public IotTypeVo setDefaultValue(int defaultValue) {
		this.defaultValue = defaultValue;
		return this;
	}
	@Override
	public String toString() {
		return "IotTypeVo [iotTypeId=" + iotTypeId + ", iotTypeCode=" + iotTypeCode + ", iotTypeAttrCode="
				+ iotTypeAttrCode + ", companyId=" + companyId + ", iotTypeNameDefault=" + iotTypeNameDefault
				+ ", iotTypeNameKo=" + iotTypeNameKo + ", iotTypeNameUs=" + iotTypeNameUs + ", iotTypeNameCn="
				+ iotTypeNameCn + ", iotTypeNameJp=" + iotTypeNameJp + ", iotTypeAttrId=" + iotTypeAttrId
				+ ", defaultValue=" + defaultValue + "]";
	}

}
