package com.alan.cms.resource.vo;

import com.alan.cms.common.vo.PageVo;

/**
 * @author 김태경
 * @return none
 * @version 1.0
 * @description alan 관리자 등록 리소스 VO 객체
 */
public class ResourceVo extends PageVo {
	private int resourceId;
	private String typeCode;
	private String resourceName;
	private String resourceAlias;
	private String resourceFileSize;
	private String resourceFileType;
	private String resourceNameOrigin;
	private String resourceUrl;
	private String resourceThumbUrl;
	private String resourceLangType;// 테마 등록 수정 페이지에서 사용자에게 다국어를 서비스 하기위한 언어 타입
	private String resourceTypeName;
	private int resourceTypeId;
	private int companyId;
	private String companyName;

	public int getResourceId() {
		return resourceId;
	}
	public ResourceVo setResourceId(int resourceId) {
		this.resourceId = resourceId;
		return this;
	}
	public String getTypeCode() {
		return typeCode;
	}
	public ResourceVo setTypeCode(String typeCode) {
		this.typeCode = typeCode;
		return this;
	}
	public String getResourceName() {
		return resourceName;
	}
	public ResourceVo setResourceName(String resourceName) {
		this.resourceName = resourceName;
		return this;
	}
	public String getResourceAlias() {
		return resourceAlias;
	}
	public ResourceVo setResourceAlias(String resourceAlias) {
		this.resourceAlias = resourceAlias;
		return this;
	}
	public String getResourceFileSize() {
		return resourceFileSize;
	}
	public ResourceVo setResourceFileSize(String resourceFileSize) {
		this.resourceFileSize = resourceFileSize;
		return this;
	}
	public String getResourceFileType() {
		return resourceFileType;
	}
	public ResourceVo setResourceFileType(String resourceFileType) {
		this.resourceFileType = resourceFileType;
		return this;
	}
	public String getResourceNameOrigin() {
		return resourceNameOrigin;
	}
	public ResourceVo setResourceNameOrigin(String resourceNameOrigin) {
		this.resourceNameOrigin = resourceNameOrigin;
		return this;
	}
	public String getResourceUrl() {
		return resourceUrl;
	}
	public ResourceVo setResourceUrl(String resourceUrl) {
		this.resourceUrl = resourceUrl;
		return this;
	}
	public String getResourceThumbUrl() {
		return resourceThumbUrl;
	}
	public ResourceVo setResourceThumbUrl(String resourceThumbUrl) {
		this.resourceThumbUrl = resourceThumbUrl;
		return this;
	}
	public String getResourceTypeName() {
		return resourceTypeName;
	}
	public ResourceVo setResourceTypeName(String resourceTypeName) {
		this.resourceTypeName = resourceTypeName;
		return this;
	}
	public String getResourceLangType() {
		return resourceLangType;
	}
	public ResourceVo setResourceLangType(String resourceLangType) {
		this.resourceLangType = resourceLangType;
		return this;
	}
	public int getResourceTypeId() {
		return resourceTypeId;
	}
	public ResourceVo setResourceTypeId(int resourceTypeId) {
		this.resourceTypeId = resourceTypeId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public ResourceVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public ResourceVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
}
