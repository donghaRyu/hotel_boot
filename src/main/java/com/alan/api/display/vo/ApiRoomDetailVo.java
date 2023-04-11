package com.alan.api.display.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 방 상세정보 관련 객체")
public class ApiRoomDetailVo {

	@Schema(description = "방 아이디")
	private int roomId;
	@Schema(description = "업체 아이디")
	private int companyId;
	@Schema(description = "방의 건물 타입 아이디")
	private int roomBuildingTypeId;
	@Schema(description = "방의 층 타입 아이디")
	private int roomFloorTypeId;
	@Schema(description = "방 이름")
	private String roomName;
	@Schema(description = "방 타입 아이디")
	private int roomTypeId;
	@Schema(description = "방의 고객 등급")
	private String roomUserGrade;
	@Schema(description = "방의 고객 지역")
	private String roomUserRegion;
	@Schema(description = "방의 고객 이름")
	private String roomUserName;
	@Schema(description = "방해금지 요청")
	private String roomNotiInterruption;
	@Schema(description = "청소 요청")
	private String roomNotiCleaning;
	@Schema(description = "식수 요청")
	private String roomNotiWater;
	@Schema(description = "수건 요청")
	private String roomNotiTowel;
	@Schema(description = "기타 요청")
	private String roomNotiEtc;
	@Schema(description = "체크인")
	private String roomCheckIn;
	@Schema(description = "방의 건물 타입 이름")
	private String roomBuildingTypeName;
	@Schema(description = "방의 층 타입 이름")
	private String roomFloorTypeName;

	public int getRoomId() {
		return roomId;
	}
	public ApiRoomDetailVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public ApiRoomDetailVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getRoomBuildingTypeId() {
		return roomBuildingTypeId;
	}
	public ApiRoomDetailVo setRoomBuildingTypeId(int roomBuildingTypeId) {
		this.roomBuildingTypeId = roomBuildingTypeId;
		return this;
	}
	public int getRoomFloorTypeId() {
		return roomFloorTypeId;
	}
	public ApiRoomDetailVo setRoomFloorTypeId(int roomFloorTypeId) {
		this.roomFloorTypeId = roomFloorTypeId;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public ApiRoomDetailVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
	public int getRoomTypeId() {
		return roomTypeId;
	}
	public ApiRoomDetailVo setRoomTypeId(int roomTypeId) {
		this.roomTypeId = roomTypeId;
		return this;
	}
	public String getRoomUserGrade() {
		return roomUserGrade;
	}
	public ApiRoomDetailVo setRoomUserGrade(String roomUserGrade) {
		this.roomUserGrade = roomUserGrade;
		return this;
	}
	public String getRoomUserRegion() {
		return roomUserRegion;
	}
	public ApiRoomDetailVo setRoomUserRegion(String roomUserRegion) {
		this.roomUserRegion = roomUserRegion;
		return this;
	}
	public String getRoomUserName() {
		return roomUserName;
	}
	public ApiRoomDetailVo setRoomUserName(String roomUserName) {
		this.roomUserName = roomUserName;
		return this;
	}
	public String getRoomNotiInterruption() {
		return roomNotiInterruption;
	}
	public ApiRoomDetailVo setRoomNotiInterruption(String roomNotiInterruption) {
		this.roomNotiInterruption = roomNotiInterruption;
		return this;
	}
	public String getRoomNotiCleaning() {
		return roomNotiCleaning;
	}
	public ApiRoomDetailVo setRoomNotiCleaning(String roomNotiCleaning) {
		this.roomNotiCleaning = roomNotiCleaning;
		return this;
	}
	public String getRoomNotiWater() {
		return roomNotiWater;
	}
	public ApiRoomDetailVo setRoomNotiWater(String roomNotiWater) {
		this.roomNotiWater = roomNotiWater;
		return this;
	}
	public String getRoomNotiTowel() {
		return roomNotiTowel;
	}
	public ApiRoomDetailVo setRoomNotiTowel(String roomNotiTowel) {
		this.roomNotiTowel = roomNotiTowel;
		return this;
	}
	public String getRoomNotiEtc() {
		return roomNotiEtc;
	}
	public ApiRoomDetailVo setRoomNotiEtc(String roomNotiEtc) {
		this.roomNotiEtc = roomNotiEtc;
		return this;
	}
	public String getRoomCheckIn() {
		return roomCheckIn;
	}
	public ApiRoomDetailVo setRoomCheckIn(String roomCheckIn) {
		this.roomCheckIn = roomCheckIn;
		return this;
	}
	public String getRoomBuildingTypeName() {
		return roomBuildingTypeName;
	}
	public ApiRoomDetailVo setRoomBuildingTypeName(String roomBuildingTypeName) {
		this.roomBuildingTypeName = roomBuildingTypeName;
		return this;
	}
	public String getRoomFloorTypeName() {
		return roomFloorTypeName;
	}
	public ApiRoomDetailVo setRoomFloorTypeName(String roomFloorTypeName) {
		this.roomFloorTypeName = roomFloorTypeName;
		return this;
	}


}
