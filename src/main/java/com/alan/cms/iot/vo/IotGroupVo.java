package com.alan.cms.iot.vo;

import com.alan.cms.common.vo.PageVo;

public class IotGroupVo extends PageVo {

	private int iotGroupId;
	private int companyId;
	private String iotGroupCode;
	private int iotGroupCount;
	private String companyName;
	private String iotGroupNameDefault;
	private String iotGroupNameKo;
	private String iotGroupNameUs;
	private String iotGroupNameCn;
	private String iotGroupNameJp;
	private String iotGroupName;


	public int getIotGroupId() {
		return iotGroupId;
	}
	public IotGroupVo setIotGroupId(int iotGroupId) {
		this.iotGroupId = iotGroupId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public IotGroupVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getIotGroupCode() {
		return iotGroupCode;
	}
	public IotGroupVo setIotGroupCode(String iotGroupCode) {
		this.iotGroupCode = iotGroupCode;
		return this;
	}
	public int getIotGroupCount() {
		return iotGroupCount;
	}
	public IotGroupVo setIotGroupCount(int iotGroupCount) {
		this.iotGroupCount = iotGroupCount;
		return this;
	}
	public String getIotGroupNameDefault() {
		return iotGroupNameDefault;
	}
	public IotGroupVo setIotGroupNameDefault(String iotGroupNameDefault) {
		this.iotGroupNameDefault = iotGroupNameDefault;
		return this;
	}
	public String getIotGroupNameKo() {
		return iotGroupNameKo;
	}
	public IotGroupVo setIotGroupNameKo(String iotGroupNameKo) {
		this.iotGroupNameKo = iotGroupNameKo;
		return this;
	}
	public String getIotGroupNameUs() {
		return iotGroupNameUs;
	}
	public IotGroupVo setIotGroupNameUs(String iotGroupNameUs) {
		this.iotGroupNameUs = iotGroupNameUs;
		return this;
	}
	public String getIotGroupNameCn() {
		return iotGroupNameCn;
	}
	public IotGroupVo setIotGroupNameCn(String iotGroupNameCn) {
		this.iotGroupNameCn = iotGroupNameCn;
		return this;
	}
	public String getIotGroupNameJp() {
		return iotGroupNameJp;
	}
	public IotGroupVo setIotGroupNameJp(String iotGroupNameJp) {
		this.iotGroupNameJp = iotGroupNameJp;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public IotGroupVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public String getIotGroupName() {
		return iotGroupName;
	}
	public IotGroupVo setIotGroupName(String iotGroupName) {
		this.iotGroupName = iotGroupName;
		return this;
	}
	@Override
	public String toString() {
		return "IotGroupVo [iotGroupId=" + iotGroupId + ", companyId=" + companyId + ", iotGroupCode=" + iotGroupCode
				+ ", iotGroupCount=" + iotGroupCount + ", companyName=" + companyName + ", iotGroupNameDefault="
				+ iotGroupNameDefault + ", iotGroupNameKo=" + iotGroupNameKo + ", iotGroupNameUs=" + iotGroupNameUs
				+ ", iotGroupNameCn=" + iotGroupNameCn + ", iotGroupNameJp=" + iotGroupNameJp + "]";
	}


}
