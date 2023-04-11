package com.alan.api.maid.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 방의 건물 타입 관련 Vo")
public class ApiRoomBuildingTypeVo {

	@Schema(description = "방의 건물 타입 아이디")
	private int roomBuildingTypeId;
	@Schema(description = "방의 건물 타입 코드")
	private String roomBuildingTypeCode;
	@Schema(description = "방의 건물 타입 이름")
	private String roomBuildingTypeName;

	public int getRoomBuildingTypeId() {
		return roomBuildingTypeId;
	}
	public ApiRoomBuildingTypeVo setRoomBuildingTypeId(int roomBuildingTypeId) {
		this.roomBuildingTypeId = roomBuildingTypeId;
		return this;
	}
	public String getRoomBuildingTypeCode() {
		return roomBuildingTypeCode;
	}
	public ApiRoomBuildingTypeVo setRoomBuildingTypeCode(String roomBuildingTypeCode) {
		this.roomBuildingTypeCode = roomBuildingTypeCode;
		return this;
	}
	public String getRoomBuildingTypeName() {
		return roomBuildingTypeName;
	}
	public ApiRoomBuildingTypeVo setRoomBuildingTypeName(String roomBuildingTypeName) {
		this.roomBuildingTypeName = roomBuildingTypeName;
		return this;
	}


}
