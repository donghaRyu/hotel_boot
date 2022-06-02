package com.alan.cms.mobile.vo;

import java.util.ArrayList;

import com.alan.cms.common.vo.PageVo;

public class MobileVo extends PageVo {

	private int mobileMenuId;
	private int companyId;
	private int beforeCompanyId;
	private String mobileMenuName;
	private String mobileMenuNameDefault;
	private String mobileMenuNameKo;
	private String mobileMenuNameUs;
	private String mobileMenuNameCn;
	private String mobileMenuNameJp;
	private int mobileMenuOrder;
	private int resourceCount;
	private String companyName;

	ArrayList<MobileResourceVo> mobileResourceVoList;

	public int getMobileMenuId() {
		return mobileMenuId;
	}
	public MobileVo setMobileMenuId(int mobileMenuId) {
		this.mobileMenuId = mobileMenuId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public MobileVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getBeforeCompanyId() {
		return beforeCompanyId;
	}
	public MobileVo setBeforeCompanyId(int beforeCompanyId) {
		this.beforeCompanyId = beforeCompanyId;
		return this;
	}
	public String getMobileMenuName() {
		return mobileMenuName;
	}
	public MobileVo setMobileMenuName(String mobileMenuName) {
		this.mobileMenuName = mobileMenuName;
		return this;
	}
	public String getMobileMenuNameDefault() {
		return mobileMenuNameDefault;
	}
	public MobileVo setMobileMenuNameDefault(String mobileMenuNameDefault) {
		this.mobileMenuNameDefault = mobileMenuNameDefault;
		return this;
	}
	public String getMobileMenuNameKo() {
		return mobileMenuNameKo;
	}
	public MobileVo setMobileMenuNameKo(String mobileMenuNameKo) {
		this.mobileMenuNameKo = mobileMenuNameKo;
		return this;
	}
	public String getMobileMenuNameUs() {
		return mobileMenuNameUs;
	}
	public MobileVo setMobileMenuNameUs(String mobileMenuNameUs) {
		this.mobileMenuNameUs = mobileMenuNameUs;
		return this;
	}
	public String getMobileMenuNameCn() {
		return mobileMenuNameCn;
	}
	public MobileVo setMobileMenuNameCn(String mobileMenuNameCn) {
		this.mobileMenuNameCn = mobileMenuNameCn;
		return this;
	}
	public String getMobileMenuNameJp() {
		return mobileMenuNameJp;
	}
	public MobileVo setMobileMenuNameJp(String mobileMenuNameJp) {
		this.mobileMenuNameJp = mobileMenuNameJp;
		return this;
	}
	public int getMobileMenuOrder() {
		return mobileMenuOrder;
	}
	public MobileVo setMobileMenuOrder(int mobileMenuOrder) {
		this.mobileMenuOrder = mobileMenuOrder;
		return this;
	}
	public int getResourceCount() {
		return resourceCount;
	}
	public MobileVo setResourceCount(int resourceCount) {
		this.resourceCount = resourceCount;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public MobileVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public ArrayList<MobileResourceVo> getMobileResourceVoList() {
		return mobileResourceVoList;
	}
	public MobileVo setMobileResourceVoList(ArrayList<MobileResourceVo> mobileResourceVoList) {
		this.mobileResourceVoList = mobileResourceVoList;
		return this;
	}

}
