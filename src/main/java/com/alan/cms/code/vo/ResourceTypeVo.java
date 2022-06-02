package com.alan.cms.code.vo;

import com.alan.cms.common.vo.DefaultVo;

public class ResourceTypeVo extends DefaultVo {

	private int resourceTypeId;
	private String typeCode;
	private String resourceTypeName;
	private String account;
	private int companyId;
	private String resourceTypeNameDefault;
	private String resourceTypeNameKo;
	private String resourceTypeNameUs;
	private String resourceTypeNameCn;
	private String resourceTypeNameJp;
	private String lang;

	public int getResourceTypeId() {
		return resourceTypeId;
	}
	public ResourceTypeVo setResourceTypeId(int resourceTypeId) {
		this.resourceTypeId = resourceTypeId;
		return this;
	}
	public String getTypeCode() {
		return typeCode;
	}
	public ResourceTypeVo setTypeCode(String typeCode) {
		this.typeCode = typeCode;
		return this;
	}
	public String getResourceTypeName() {
		return resourceTypeName;
	}
	public ResourceTypeVo setResourceTypeName(String resourceTypeName) {
		this.resourceTypeName = resourceTypeName;
		return this;
	}

	public String getAccount() {
		return account;
	}
	public ResourceTypeVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public ResourceTypeVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getResourceTypeNameDefault() {
		return resourceTypeNameDefault;
	}
	public ResourceTypeVo setResourceTypeNameDefault(String resourceTypeNameDefault) {
		this.resourceTypeNameDefault = resourceTypeNameDefault;
		return this;
	}
	public String getResourceTypeNameKo() {
		return resourceTypeNameKo;
	}
	public ResourceTypeVo setResourceTypeNameKo(String resourceTypeNameKo) {
		this.resourceTypeNameKo = resourceTypeNameKo;
		return this;
	}
	public String getResourceTypeNameUs() {
		return resourceTypeNameUs;
	}
	public ResourceTypeVo setResourceTypeNameUs(String resourceTypeNameUs) {
		this.resourceTypeNameUs = resourceTypeNameUs;
		return this;
	}
	public String getResourceTypeNameCn() {
		return resourceTypeNameCn;
	}
	public ResourceTypeVo setResourceTypeNameCn(String resourceTypeNameCn) {
		this.resourceTypeNameCn = resourceTypeNameCn;
		return this;
	}
	public String getResourceTypeNameJp() {
		return resourceTypeNameJp;
	}
	public ResourceTypeVo setResourceTypeNameJp(String resourceTypeNameJp) {
		this.resourceTypeNameJp = resourceTypeNameJp;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public ResourceTypeVo setLang(String lang) {
		this.lang = lang;
		return this;
	}
}
