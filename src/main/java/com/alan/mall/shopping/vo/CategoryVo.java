package com.alan.mall.shopping.vo;

import com.alan.cms.common.vo.PageVo;

import io.swagger.v3.oas.annotations.media.Schema;

public class CategoryVo extends PageVo{
	@Schema(description = "카테고리 아이디")
	private int categoryId = 0;
	@Schema(description = "업체 아이디")
	private int companyId = 0;
	@Schema(description = "업체 이름")
	private String companyName = "";
	//multi lang을 위한 alias
	@Schema(description = "카테고리 이름")
	private String categoryName = "";
	@Schema(description = "카테고리 코드")
	private String categoryCode = "";
	@Schema(description = "카테고리 이름(기본)")
	private String categoryNameDefault = "";
	@Schema(description = "카테고리 이름(한글)")
	private String categoryNameKo = "";
	@Schema(description = "카테고리 이름(영어)")
	private String categoryNameUs = "";
	@Schema(description = "카테고리 이름(중어)")
	private String categoryNameCn = "";
	@Schema(description = "카테고리 이름(일어)")
	private String categoryNameJp = "";
	
	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getCategoryCode() {
		return categoryCode;
	}

	public void setCategoryCode(String categoryCode) {
		this.categoryCode = categoryCode;
	}

	public String getCategoryNameDefault() {
		return categoryNameDefault;
	}

	public void setCategoryNameDefault(String categoryNameDefault) {
		this.categoryNameDefault = categoryNameDefault;
	}

	public String getCategoryNameKo() {
		return categoryNameKo;
	}

	public void setCategoryNameKo(String categoryNameKo) {
		this.categoryNameKo = categoryNameKo;
	}

	public String getCategoryNameUs() {
		return categoryNameUs;
	}

	public void setCategoryNameUs(String categoryNameUs) {
		this.categoryNameUs = categoryNameUs;
	}

	public String getCategoryNameCn() {
		return categoryNameCn;
	}

	public void setCategoryNameCn(String categoryNameCn) {
		this.categoryNameCn = categoryNameCn;
	}

	public String getCategoryNameJp() {
		return categoryNameJp;
	}

	public void setCategoryNameJp(String categoryNameJp) {
		this.categoryNameJp = categoryNameJp;
	}

	@Override
	public String toString() {
		return "CategoryVo [categoryId=" + categoryId + ", companyId=" + companyId + ", companyName=" + companyName 
				+ ", categoryName=" + categoryName + ", categoryCode=" + categoryCode
				+ ", categoryNameDefault=" + categoryNameDefault + ", categoryNameKo=" + categoryNameKo
				+ ", categoryNameUs=" + categoryNameUs + ", categoryNameCn=" + categoryNameCn + ", categoryNameJp="
				+ categoryNameJp + "]";
	}

	
}
