package com.alan.cms.log.vo;

import com.alan.cms.common.vo.PageVo;

public class DisplayLoginLogVo extends PageVo {

	private int displayLogId;
	private int displayId;
	private int displayTypeId;
	private String loginActionType;
	private String accessToken;
	private int companyId;
	private String loginIp;
	private String serverIp;
	private String companyName;
	private String displayTypeName;
	private String model;
	private String roomName;

	public int getDisplayLogId() {
		return displayLogId;
	}

	public DisplayLoginLogVo setDisplayLogId(int displayLogId) {
		this.displayLogId = displayLogId;
		return this;
	}

	public int getDisplayId() {
		return displayId;
	}

	public DisplayLoginLogVo setDisplayId(int displayId) {
		this.displayId = displayId;
		return this;
	}

	public int getDisplayTypeId() {
		return displayTypeId;
	}

	public DisplayLoginLogVo setDisplayTypeId(int displayTypeId) {
		this.displayTypeId = displayTypeId;
		return this;
	}

	public String getLoginActionType() {
		return loginActionType;
	}

	public DisplayLoginLogVo setLoginActionType(String loginActionType) {
		this.loginActionType = loginActionType;
		return this;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public DisplayLoginLogVo setAccessToken(String accessToken) {
		this.accessToken = accessToken;
		return this;
	}

	public int getCompanyId() {
		return companyId;
	}

	public DisplayLoginLogVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}

	public String getLoginIp() {
		return loginIp;
	}

	public DisplayLoginLogVo setLoginIp(String loginIp) {
		this.loginIp = loginIp;
		return this;
	}

	public String getServerIp() {
		return serverIp;
	}

	public DisplayLoginLogVo setServerIp(String serverIp) {
		this.serverIp = serverIp;
		return this;
	}

	public String getCompanyName() {
		return companyName;
	}

	public DisplayLoginLogVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}

	public String getDisplayTypeName() {
		return displayTypeName;
	}

	public DisplayLoginLogVo setDisplayTypeName(String displayTypeName) {
		this.displayTypeName = displayTypeName;
		return this;
	}

	public String getModel() {
		return model;
	}

	public DisplayLoginLogVo setModel(String model) {
		this.model = model;
		return this;
	}

	public String getRoomName() {
		return roomName;
	}

	public DisplayLoginLogVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}

}
