package com.alan.socket;

public class SocketVo {

	private int companyId;
	private int roomId;
	private int id;
	private String authType; //manager | user

	public int getCompanyId() {
		return companyId;
	}
	public SocketVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getRoomId() {
		return roomId;
	}
	public SocketVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public int getId() {
		return id;
	}
	public SocketVo setId(int id) {
		this.id = id;
		return this;
	}
	public String getAuthType() {
		return authType;
	}
	public SocketVo setAuthType(String authType) {
		this.authType = authType;
		return this;
	}
	@Override
	public String toString() {
		return "SocketVo [companyId=" + companyId + ", roomId=" + roomId + ", id=" + id + ", authType=" + authType
				+ "]";
	}


}
