package com.alan.cms.log.vo;

import com.alan.cms.common.vo.PageVo;

public class IotLogVo extends PageVo{

	private int companyId;
	private int roomId;
	private int iotId;
	private int iotStatus;
	private String iotName;
	private String iotTypeCode;
	private String iotTypeName;
	private String companyName;
	private String roomName;

	public int getCompanyId() {
		return companyId;
	}
	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}
	public int getRoomId() {
		return roomId;
	}
	public void setRoomId(int roomId) {
		this.roomId = roomId;
	}
	public int getIotId() {
		return iotId;
	}
	public void setIotId(int iotId) {
		this.iotId = iotId;
	}
	public int getIotStatus() {
		return iotStatus;
	}
	public void setIotStatus(int iotStatus) {
		this.iotStatus = iotStatus;
	}
	public String getIotName() {
		return iotName;
	}
	public void setIotName(String iotName) {
		this.iotName = iotName;
	}
	public String getIotTypeCode() {
		return iotTypeCode;
	}
	public void setIotTypeCode(String iotTypeCode) {
		this.iotTypeCode = iotTypeCode;
	}
	public String getIotTypeName() {
		return iotTypeName;
	}
	public void setIotTypeName(String iotTypeName) {
		this.iotTypeName = iotTypeName;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getRoomName() {
		return roomName;
	}
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}


}
