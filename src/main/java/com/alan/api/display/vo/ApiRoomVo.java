package com.alan.api.display.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 방 관련 객체")
public class ApiRoomVo {
	@Schema(description = "방 아이디")
	private int roomId;
	@Schema(description = "방 이름")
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
