package com.alan.cms.theme.vo;

import java.util.ArrayList;

import com.alan.cms.common.vo.PageVo;

public class ThemeVo extends PageVo{
	private int themeId;
	private String themeName;
	private String themeData;
	private int themePageCount;
	private String themeResourceList;
	private String themePageIdList;
	private int companyId;
	private String companyName;
	private ArrayList<Integer> companyIdList;
	private String isGroupSearch;

	public int getThemeId() {
		return themeId;
	}
	public ThemeVo setThemeId(int themeId) {
		this.themeId = themeId;
		return this;
	}
	public String getThemeName() {
		return themeName;
	}
	public ThemeVo setThemeName(String themeName) {
		this.themeName = themeName;
		return this;
	}
	public String getThemeData() {
		return themeData;
	}
	public int getThemePageCount() {
		return themePageCount;
	}
	public ThemeVo setThemePageCount(int themePageCount) {
		this.themePageCount = themePageCount;
		return this;
	}
	public String getThemeResourceList() {
		return themeResourceList;
	}
	public ThemeVo setThemeResourceList(String themeResourceList) {
		this.themeResourceList = themeResourceList;
		return this;
	}
	public String getThemePageIdList() {
		return themePageIdList;
	}
	public ThemeVo setThemePageIdList(String themePageIdList) {
		this.themePageIdList = themePageIdList;
		return this;
	}
	public ThemeVo setThemeData(String themeData) {
		this.themeData = themeData;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public ThemeVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public ThemeVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public ArrayList<Integer> getCompanyIdList() {
		return companyIdList;
	}
	public ThemeVo setCompanyIdList(ArrayList<Integer> companyIdList) {
		this.companyIdList = companyIdList;
		return this;
	}
	public String getIsGroupSearch() {
		return isGroupSearch;
	}
	public ThemeVo setIsGroupSearch(String isGroupSearch) {
		this.isGroupSearch = isGroupSearch;
		return this;
	}

}
