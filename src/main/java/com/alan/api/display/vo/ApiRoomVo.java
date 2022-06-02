package com.alan.api.display.vo;

public class ApiRoomVo {
	private int roomId;
	private String roomName;
	public int getRoomId() {
		return roomId;
	}
	public ApiRoomVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public ApiRoomVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
}
