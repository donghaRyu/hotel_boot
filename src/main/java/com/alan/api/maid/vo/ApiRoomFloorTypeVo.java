package com.alan.api.maid.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 방의 건물 타입 관련 Vo")
public class ApiRoomFloorTypeVo {

	@Schema(description = "방의 층 타입 아이디")
	private int roomFloorTypeId;
	@Schema(description = "방의 층 타입 코드")
	private String roomFloorTypeCode;
	@Schema(description = "방의 층 타입 이름")
	private String roomFloorTypeName;

	public int getRoomFloorTypeId() {
		return roomFloorTypeId;
	}
	public ApiRoomFloorTypeVo setRoomFloorTypeId(int roomFloorTypeId) {
		this.roomFloorTypeId = roomFloorTypeId;
		return this;
	}
	public String getRoomFloorTypeCode() {
		return roomFloorTypeCode;
	}
	public ApiRoomFloorTypeVo setRoomFloorTypeCode(String roomFloorTypeCode) {
		this.roomFloorTypeCode = roomFloorTypeCode;
		return this;
	}
	public String getRoomFloorTypeName() {
		return roomFloorTypeName;
	}
	public ApiRoomFloorTypeVo setRoomFloorTypeName(String roomFloorTypeName) {
		this.roomFloorTypeName = roomFloorTypeName;
		return this;
	}

}
