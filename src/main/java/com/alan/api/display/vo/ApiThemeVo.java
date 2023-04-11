package com.alan.api.display.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 테마 관련 객체")
public class ApiThemeVo {

	@Schema(description = "테마 아이디")
	private int themeId;
	@Schema(description = "테마 이름")
	private String themeName;
	@Schema(description = "테마 데이터")
	private String themeData;
	@Schema(description = "테마 자원 리스트")
	private String themeResourceList;

	public int getThemeId() {
		return themeId;
	}
	public ApiThemeVo setThemeId(int themeId) {
		this.themeId = themeId;
		return this;
	}
	public String getThemeName() {
		return themeName;
	}
	public ApiThemeVo setThemeName(String themeName) {
		this.themeName = themeName;
		return this;
	}
	public String getThemeData() {
		return themeData;
	}
	public ApiThemeVo setThemeData(String themeData) {
		this.themeData = themeData;
		return this;
	}
	public String getThemeResourceList() {
		return themeResourceList;
	}
	public ApiThemeVo setThemeResourceList(String themeResourceList) {
		this.themeResourceList = themeResourceList;
		return this;
	}



}
