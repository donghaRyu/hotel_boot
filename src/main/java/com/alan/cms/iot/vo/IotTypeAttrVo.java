package com.alan.cms.iot.vo;

import com.alan.cms.common.vo.PageVo;

public class IotTypeAttrVo extends PageVo{

	private int iotTypeAttrId;
	private String iotTypeAttrCode;
	private int companyId;
	private int defaultValue;
	private int maxValue;
	private int minValue;
	private String attrType;


	public int getIotTypeAttrId() {
		return iotTypeAttrId;
	}
	public IotTypeAttrVo setIotTypeAttrId(int iotTypeAttrId) {
		this.iotTypeAttrId = iotTypeAttrId;
		return this;
	}
	public String getIotTypeAttrCode() {
		return iotTypeAttrCode;
	}
	public IotTypeAttrVo setIotTypeAttrCode(String iotTypeAttrCode) {
		this.iotTypeAttrCode = iotTypeAttrCode;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public IotTypeAttrVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getDefaultValue() {
		return defaultValue;
	}
	public IotTypeAttrVo setDefaultValue(int defaultValue) {
		this.defaultValue = defaultValue;
		return this;
	}
	public int getMaxValue() {
		return maxValue;
	}
	public IotTypeAttrVo setMaxValue(int maxValue) {
		this.maxValue = maxValue;
		return this;
	}
	public int getMinValue() {
		return minValue;
	}
	public IotTypeAttrVo setMinValue(int minValue) {
		this.minValue = minValue;
		return this;
	}
	public String getAttrType() {
		return attrType;
	}
	public IotTypeAttrVo setAttrType(String attrType) {
		this.attrType = attrType;
		return this;
	}
	@Override
	public String toString() {
		return "IotTypeAttrVo [iotTypeAttrId=" + iotTypeAttrId + ", iotTypeAttrCode=" + iotTypeAttrCode + ", companyId="
				+ companyId + ", defaultValue=" + defaultValue + ", maxValue=" + maxValue + ", minValue=" + minValue
				+ ", attrType=" + attrType + "]";
	}

}
