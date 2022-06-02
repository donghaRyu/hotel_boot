package com.alan.cms.layout.vo;

import com.alan.cms.common.vo.PageVo;

public class LayoutVo extends PageVo{

	private int layoutTemplateId;
	private String layoutTemplateName;
	private String layoutTemplateNameDefault;
	private String layoutTemplateNameKo;
	private String layoutTemplateNameUs;
	private String layoutTemplateNameCn;
	private String layoutTemplateNameJp;
	private String layoutTemplateCode;
	private String layoutTemplateData;
	private String layoutTemplatePageType;
	private String account;
	private String typeCode;
	private String lang;

	public int getLayoutTemplateId() {
		return layoutTemplateId;
	}
	public LayoutVo setLayoutTemplateId(int layoutTemplateId) {
		this.layoutTemplateId = layoutTemplateId;
		return this;
	}
	public String getLayoutTemplateName() {
		return layoutTemplateName;
	}
	public LayoutVo setLayoutTemplateName(String layoutTemplateName) {
		this.layoutTemplateName = layoutTemplateName;
		return this;
	}
	public String getLayoutTemplateNameDefault() {
		return layoutTemplateNameDefault;
	}
	public LayoutVo setLayoutTemplateNameDefault(String layoutTemplateNameDefault) {
		this.layoutTemplateNameDefault = layoutTemplateNameDefault;
		return this;
	}
	public String getLayoutTemplateNameKo() {
		return layoutTemplateNameKo;
	}
	public LayoutVo setLayoutTemplateNameKo(String layoutTemplateNameKo) {
		this.layoutTemplateNameKo = layoutTemplateNameKo;
		return this;
	}
	public String getLayoutTemplateNameUs() {
		return layoutTemplateNameUs;
	}
	public LayoutVo setLayoutTemplateNameUs(String layoutTemplateNameUs) {
		this.layoutTemplateNameUs = layoutTemplateNameUs;
		return this;
	}
	public String getLayoutTemplateNameCn() {
		return layoutTemplateNameCn;
	}
	public LayoutVo setLayoutTemplateNameCn(String layoutTemplateNameCn) {
		this.layoutTemplateNameCn = layoutTemplateNameCn;
		return this;
	}
	public String getLayoutTemplateNameJp() {
		return layoutTemplateNameJp;
	}
	public LayoutVo setLayoutTemplateNameJp(String layoutTemplateNameJp) {
		this.layoutTemplateNameJp = layoutTemplateNameJp;
		return this;
	}
	public String getLayoutTemplateCode() {
		return layoutTemplateCode;
	}
	public LayoutVo setLayoutTemplateCode(String layoutTemplateCode) {
		this.layoutTemplateCode = layoutTemplateCode;
		return this;
	}
	public String getLayoutTemplateData() {
		return layoutTemplateData;
	}
	public LayoutVo setLayoutTemplateData(String layoutTemplateData) {
		this.layoutTemplateData = layoutTemplateData;
		return this;
	}
	public String getLayoutTemplatePageType() {
		return layoutTemplatePageType;
	}
	public LayoutVo setLayoutTemplatePageType(String layoutTemplatePageType) {
		this.layoutTemplatePageType = layoutTemplatePageType;
		return this;
	}
	public String getAccount() {
		return account;
	}
	public LayoutVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public String getTypeCode() {
		return typeCode;
	}
	public LayoutVo setTypeCode(String typeCode) {
		this.typeCode = typeCode;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public LayoutVo setLang(String lang) {
		this.lang = lang;
		return this;
	}

}
