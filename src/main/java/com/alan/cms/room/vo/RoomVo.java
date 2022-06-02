package com.alan.cms.room.vo;

import java.util.ArrayList;

import com.alan.cms.common.vo.PageVo;

/**
 * @author 김태경
 * @return none
 * @version 1.0
 * @description 계정정보 VO 객체
 */
public class RoomVo extends PageVo{
	private int roomId;
	private int companyId;

	private int roomBuildingTypeId;
	private int roomFloorTypeId;
	private String roomName;
	private int roomTypeId;
	private String roomBuildingTypeCode;
	private String roomFloorTypeCode;
	private String roomTypeCode;
	private String roomBuildingTypeName;
	private String roomFloorTypeName;
	private String roomTypeName;
	private String roomUserGrade;
	private String roomUserRegion;
	private String roomUserName;
	private String roomNotiInterruption;
	private String roomNotiCleaning;
	private String roomNotiWater;
	private String roomNotiTowel;
	private String roomNotiEtc;
	private String roomCheckIn;
	private String account;
	private String themeName;
	private String action;
	private String messageKo;
	private String messageUs;
	private String messageCn;
	private String messageJp;
	private String companyName;
	private ArrayList<Integer> companyIdList;
	private String roomAccessToken;
	public int getRoomId() {
		return roomId;
	}
	public RoomVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public RoomVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getRoomBuildingTypeId() {
		return roomBuildingTypeId;
	}
	public RoomVo setRoomBuildingTypeId(int roomBuildingTypeId) {
		this.roomBuildingTypeId = roomBuildingTypeId;
		return this;
	}
	public int getRoomFloorTypeId() {
		return roomFloorTypeId;
	}
	public RoomVo setRoomFloorTypeId(int roomFloorTypeId) {
		this.roomFloorTypeId = roomFloorTypeId;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public RoomVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
	public int getRoomTypeId() {
		return roomTypeId;
	}
	public RoomVo setRoomTypeId(int roomTypeId) {
		this.roomTypeId = roomTypeId;
		return this;
	}
	public String getRoomBuildingTypeCode() {
		return roomBuildingTypeCode;
	}
	public RoomVo setRoomBuildingTypeCode(String roomBuildingTypeCode) {
		this.roomBuildingTypeCode = roomBuildingTypeCode;
		return this;
	}
	public String getRoomFloorTypeCode() {
		return roomFloorTypeCode;
	}
	public RoomVo setRoomFloorTypeCode(String roomFloorTypeCode) {
		this.roomFloorTypeCode = roomFloorTypeCode;
		return this;
	}
	public String getRoomTypeCode() {
		return roomTypeCode;
	}
	public RoomVo setRoomTypeCode(String roomTypeCode) {
		this.roomTypeCode = roomTypeCode;
		return this;
	}
	public String getRoomBuildingTypeName() {
		return roomBuildingTypeName;
	}
	public RoomVo setRoomBuildingTypeName(String roomBuildingTypeName) {
		this.roomBuildingTypeName = roomBuildingTypeName;
		return this;
	}
	public String getRoomFloorTypeName() {
		return roomFloorTypeName;
	}
	public RoomVo setRoomFloorTypeName(String roomFloorTypeName) {
		this.roomFloorTypeName = roomFloorTypeName;
		return this;
	}
	public String getRoomTypeName() {
		return roomTypeName;
	}
	public RoomVo setRoomTypeName(String roomTypeName) {
		this.roomTypeName = roomTypeName;
		return this;
	}
	public String getRoomUserGrade() {
		return roomUserGrade;
	}
	public RoomVo setRoomUserGrade(String roomUserGrade) {
		this.roomUserGrade = roomUserGrade;
		return this;
	}
	public String getRoomUserRegion() {
		return roomUserRegion;
	}
	public RoomVo setRoomUserRegion(String roomUserRegion) {
		this.roomUserRegion = roomUserRegion;
		return this;
	}
	public String getRoomUserName() {
		return roomUserName;
	}
	public RoomVo setRoomUserName(String roomUserName) {
		this.roomUserName = roomUserName;
		return this;
	}
	public String getRoomNotiInterruption() {
		return roomNotiInterruption;
	}
	public RoomVo setRoomNotiInterruption(String roomNotiInterruption) {
		this.roomNotiInterruption = roomNotiInterruption;
		return this;
	}
	public String getRoomNotiCleaning() {
		return roomNotiCleaning;
	}
	public RoomVo setRoomNotiCleaning(String roomNotiCleaning) {
		this.roomNotiCleaning = roomNotiCleaning;
		return this;
	}
	public String getRoomNotiWater() {
		return roomNotiWater;
	}
	public RoomVo setRoomNotiWater(String roomNotiWater) {
		this.roomNotiWater = roomNotiWater;
		return this;
	}
	public String getRoomNotiTowel() {
		return roomNotiTowel;
	}
	public RoomVo setRoomNotiTowel(String roomNotiTowel) {
		this.roomNotiTowel = roomNotiTowel;
		return this;
	}
	public String getRoomNotiEtc() {
		return roomNotiEtc;
	}
	public RoomVo setRoomNotiEtc(String roomNotiEtc) {
		this.roomNotiEtc = roomNotiEtc;
		return this;
	}
	public String getRoomCheckIn() {
		return roomCheckIn;
	}
	public RoomVo setRoomCheckIn(String roomCheckIn) {
		this.roomCheckIn = roomCheckIn;
		return this;
	}
	public String getAccount() {
		return account;
	}
	public RoomVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public String getThemeName() {
		return themeName;
	}
	public RoomVo setThemeName(String themeName) {
		this.themeName = themeName;
		return this;
	}
	public String getAction() {
		return action;
	}
	public RoomVo setAction(String action) {
		this.action = action;
		return this;
	}
	public String getMessageKo() {
		return messageKo;
	}
	public RoomVo setMessageKo(String messageKo) {
		this.messageKo = messageKo;
		return this;
	}
	public String getMessageUs() {
		return messageUs;
	}
	public RoomVo setMessageUs(String messageUs) {
		this.messageUs = messageUs;
		return this;
	}
	public String getMessageCn() {
		return messageCn;
	}
	public RoomVo setMessageCn(String messageCn) {
		this.messageCn = messageCn;
		return this;
	}
	public String getMessageJp() {
		return messageJp;
	}
	public RoomVo setMessageJp(String messageJp) {
		this.messageJp = messageJp;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public RoomVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public ArrayList<Integer> getCompanyIdList() {
		return companyIdList;
	}
	public RoomVo setCompanyIdList(ArrayList<Integer> companyIdList) {
		this.companyIdList = companyIdList;
		return this;
	}
	public String getRoomAccessToken() {
		return roomAccessToken;
	}
	public RoomVo setRoomAccessToken(String roomAccessToken) {
		this.roomAccessToken = roomAccessToken;
		return this;
	}


}
