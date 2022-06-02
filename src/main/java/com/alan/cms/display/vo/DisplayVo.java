package com.alan.cms.display.vo;

import com.alan.cms.common.vo.PageVo;

public class DisplayVo extends PageVo {

	private int displayId;
	private int companyId;
	private int displayTypeId;
	private int roomId;
	private int themeId;
	private String model;
	private String osVer;
	private String ip;
	private String appKey;
	private String pw;
	private String loginStatus;
	private String accessToken;
	private String serverIp;

	private String companyName;
	private String displayTypeName;
	private String roomName;
	private String themeName;

	public int getDisplayId() {
		return displayId;
	}
	public DisplayVo setDisplayId(int displayId) {
		this.displayId = displayId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public DisplayVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getDisplayTypeId() {
		return displayTypeId;
	}
	public DisplayVo setDisplayTypeId(int displayTypeId) {
		this.displayTypeId = displayTypeId;
		return this;
	}
	public int getRoomId() {
		return roomId;
	}
	public DisplayVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public int getThemeId() {
		return themeId;
	}
	public DisplayVo setThemeId(int themeId) {
		this.themeId = themeId;
		return this;
	}
	public String getModel() {
		return model;
	}
	public DisplayVo setModel(String model) {
		this.model = model;
		return this;
	}
	public String getOsVer() {
		return osVer;
	}
	public DisplayVo setOsVer(String osVer) {
		this.osVer = osVer;
		return this;
	}
	public String getIp() {
		return ip;
	}
	public DisplayVo setIp(String ip) {
		this.ip = ip;
		return this;
	}
	public String getAppKey() {
		return appKey;
	}
	public DisplayVo setAppKey(String appKey) {
		this.appKey = appKey;
		return this;
	}
	public String getPw() {
		return pw;
	}
	public DisplayVo setPw(String pw) {
		this.pw = pw;
		return this;
	}
	public String getLoginStatus() {
		return loginStatus;
	}
	public DisplayVo setLoginStatus(String loginStatus) {
		this.loginStatus = loginStatus;
		return this;
	}
	public String getAccessToken() {
		return accessToken;
	}
	public DisplayVo setAccessToken(String accessToken) {
		this.accessToken = accessToken;
		return this;
	}
	public String getServerIp() {
		return serverIp;
	}
	public DisplayVo setServerIp(String serverIp) {
		this.serverIp = serverIp;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public DisplayVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public String getDisplayTypeName() {
		return displayTypeName;
	}
	public DisplayVo setDisplayTypeName(String displayTypeName) {
		this.displayTypeName = displayTypeName;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public DisplayVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
	public String getThemeName() {
		return themeName;
	}
	public DisplayVo setThemeName(String themeName) {
		this.themeName = themeName;
		return this;
	}
}
