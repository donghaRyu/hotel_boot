package com.alan.cms.position.vo;

import com.alan.cms.common.vo.PageVo;

public class RoomBuildingTypeVo extends PageVo{
	private int roomBuildingTypeId;
	private String roomBuildingTypeCode;
	private String roomBuildingTypeName;
	private String account;
	private int companyId;

	public int getRoomBuildingTypeId() {
		return roomBuildingTypeId;
	}
	public RoomBuildingTypeVo setRoomBuildingTypeId(int roomBuildingTypeId) {
		this.roomBuildingTypeId = roomBuildingTypeId;
		return this;
	}
	public String getRoomBuildingTypeCode() {
		return roomBuildingTypeCode;
	}
	public RoomBuildingTypeVo setRoomBuildingTypeCode(String roomBuildingTypeCode) {
		this.roomBuildingTypeCode = roomBuildingTypeCode;
		return this;
	}
	public String getRoomBuildingTypeName() {
		return roomBuildingTypeName;
	}
	public RoomBuildingTypeVo setRoomBuildingTypeName(String roomBuildingTypeName) {
		this.roomBuildingTypeName = roomBuildingTypeName;
		return this;
	}
	public String getAccount() {
		return account;
	}
	public RoomBuildingTypeVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public RoomBuildingTypeVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
}
