package com.alan.cms.position.vo;

import com.alan.cms.common.vo.PageVo;

public class RoomFloorTypeVo extends PageVo {
	private int roomFloorTypeId;
	private String roomFloorTypeCode;
	private String roomFloorTypeName;
	private String account;
	private int companyId;

	public int getRoomFloorTypeId() {
		return roomFloorTypeId;
	}
	public RoomFloorTypeVo setRoomFloorTypeId(int roomFloorTypeId) {
		this.roomFloorTypeId = roomFloorTypeId;
		return this;
	}
	public String getRoomFloorTypeCode() {
		return roomFloorTypeCode;
	}
	public RoomFloorTypeVo setRoomFloorTypeCode(String roomFloorTypeCode) {
		this.roomFloorTypeCode = roomFloorTypeCode;
		return this;
	}
	public String getRoomFloorTypeName() {
		return roomFloorTypeName;
	}
	public RoomFloorTypeVo setRoomFloorTypeName(String roomFloorTypeName) {
		this.roomFloorTypeName = roomFloorTypeName;
		return this;
	}
	public String getAccount() {
		return account;
	}
	public RoomFloorTypeVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public RoomFloorTypeVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}

}
