package com.alan.cms.iot.vo;

import com.alan.cms.common.vo.PageVo;

public class IotVo extends PageVo {

	private int iotId;
	private int companyId;
	private String companyName;
	private int roomId;
	private String roomName;
	private String iotStatus;
	private String iotNameDefault;
	private String iotNameKo;
	private String iotNameUs;
	private String iotNameCn;
	private String iotNameJp;

	private int iotGroupId;
	private int iotGroupCount;
	private String iotGroupCode;
	private String iotGroupNameDefault;
	private String iotGroupNameKo;
	private String iotGroupNameUs;
	private String iotGroupNameCn;
	private String iotGroupNameJp;

	private int iotTypeId;
	private String iotTypeCode;
	private String iotTypeNameDefault;
	private String iotTypeNameKo;
	private String iotTypeNameUs;
	private String iotTypeNameCn;
	private String iotTypeNameJp;


	private String iotTypeAttrCode;
	private int defaultValue;
	private int maxValue;
	private int minValue;
	private String attrType;

	private int iotControllerId;
	private String controllerAlias;
	private String controllerMacAddress;
	private String controllerPosition;

	private int iotReceiverId;
	private String receiverMacAddress;
	private String receiverAlias;
	private String receiverPosition;

	private String iotName;
	private String iotGroupName;
	private String iotTypeName;

	public int getIotId() {
		return iotId;
	}
	public IotVo setIotId(int iotId) {
		this.iotId = iotId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public IotVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public IotVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public int getRoomId() {
		return roomId;
	}
	public IotVo setRoomId(int roomId) {
		this.roomId = roomId;
		return this;
	}
	public String getRoomName() {
		return roomName;
	}
	public IotVo setRoomName(String roomName) {
		this.roomName = roomName;
		return this;
	}
	public String getIotStatus() {
		return iotStatus;
	}
	public IotVo setIotStatus(String iotStatus) {
		this.iotStatus = iotStatus;
		return this;
	}
	public String getIotNameDefault() {
		return iotNameDefault;
	}
	public IotVo setIotNameDefault(String iotNameDefault) {
		this.iotNameDefault = iotNameDefault;
		return this;
	}
	public String getIotNameKo() {
		return iotNameKo;
	}
	public IotVo setIotNameKo(String iotNameKo) {
		this.iotNameKo = iotNameKo;
		return this;
	}
	public String getIotNameUs() {
		return iotNameUs;
	}
	public IotVo setIotNameUs(String iotNameUs) {
		this.iotNameUs = iotNameUs;
		return this;
	}
	public String getIotNameCn() {
		return iotNameCn;
	}
	public IotVo setIotNameCn(String iotNameCn) {
		this.iotNameCn = iotNameCn;
		return this;
	}
	public String getIotNameJp() {
		return iotNameJp;
	}
	public IotVo setIotNameJp(String iotNameJp) {
		this.iotNameJp = iotNameJp;
		return this;
	}
	public int getIotGroupId() {
		return iotGroupId;
	}
	public IotVo setIotGroupId(int iotGroupId) {
		this.iotGroupId = iotGroupId;
		return this;
	}
	public int getIotGroupCount() {
		return iotGroupCount;
	}
	public IotVo setIotGroupCount(int iotGroupCount) {
		this.iotGroupCount = iotGroupCount;
		return this;
	}
	public String getIotGroupCode() {
		return iotGroupCode;
	}
	public IotVo setIotGroupCode(String iotGroupCode) {
		this.iotGroupCode = iotGroupCode;
		return this;
	}
	public String getIotGroupNameDefault() {
		return iotGroupNameDefault;
	}
	public IotVo setIotGroupNameDefault(String iotGroupNameDefault) {
		this.iotGroupNameDefault = iotGroupNameDefault;
		return this;
	}
	public String getIotGroupNameKo() {
		return iotGroupNameKo;
	}
	public IotVo setIotGroupNameKo(String iotGroupNameKo) {
		this.iotGroupNameKo = iotGroupNameKo;
		return this;
	}
	public String getIotGroupNameUs() {
		return iotGroupNameUs;
	}
	public IotVo setIotGroupNameUs(String iotGroupNameUs) {
		this.iotGroupNameUs = iotGroupNameUs;
		return this;
	}
	public String getIotGroupNameCn() {
		return iotGroupNameCn;
	}
	public IotVo setIotGroupNameCn(String iotGroupNameCn) {
		this.iotGroupNameCn = iotGroupNameCn;
		return this;
	}
	public String getIotGroupNameJp() {
		return iotGroupNameJp;
	}
	public IotVo setIotGroupNameJp(String iotGroupNameJp) {
		this.iotGroupNameJp = iotGroupNameJp;
		return this;
	}
	public int getIotTypeId() {
		return iotTypeId;
	}
	public IotVo setIotTypeId(int iotTypeId) {
		this.iotTypeId = iotTypeId;
		return this;
	}
	public String getIotTypeCode() {
		return iotTypeCode;
	}
	public IotVo setIotTypeCode(String iotTypeCode) {
		this.iotTypeCode = iotTypeCode;
		return this;
	}
	public String getIotTypeNameDefault() {
		return iotTypeNameDefault;
	}
	public IotVo setIotTypeNameDefault(String iotTypeNameDefault) {
		this.iotTypeNameDefault = iotTypeNameDefault;
		return this;
	}
	public String getIotTypeNameKo() {
		return iotTypeNameKo;
	}
	public IotVo setIotTypeNameKo(String iotTypeNameKo) {
		this.iotTypeNameKo = iotTypeNameKo;
		return this;
	}
	public String getIotTypeNameUs() {
		return iotTypeNameUs;
	}
	public IotVo setIotTypeNameUs(String iotTypeNameUs) {
		this.iotTypeNameUs = iotTypeNameUs;
		return this;
	}
	public String getIotTypeNameCn() {
		return iotTypeNameCn;
	}
	public IotVo setIotTypeNameCn(String iotTypeNameCn) {
		this.iotTypeNameCn = iotTypeNameCn;
		return this;
	}
	public String getIotTypeNameJp() {
		return iotTypeNameJp;
	}
	public IotVo setIotTypeNameJp(String iotTypeNameJp) {
		this.iotTypeNameJp = iotTypeNameJp;
		return this;
	}
	public String getIotTypeAttrCode() {
		return iotTypeAttrCode;
	}
	public IotVo setIotTypeAttrCode(String iotTypeAttrCode) {
		this.iotTypeAttrCode = iotTypeAttrCode;
		return this;
	}
	public int getDefaultValue() {
		return defaultValue;
	}
	public IotVo setDefaultValue(int defaultValue) {
		this.defaultValue = defaultValue;
		return this;
	}
	public int getMaxValue() {
		return maxValue;
	}
	public IotVo setMaxValue(int maxValue) {
		this.maxValue = maxValue;
		return this;
	}
	public int getMinValue() {
		return minValue;
	}
	public IotVo setMinValue(int minValue) {
		this.minValue = minValue;
		return this;
	}
	public String getAttrType() {
		return attrType;
	}
	public IotVo setAttrType(String attrType) {
		this.attrType = attrType;
		return this;
	}
	public int getIotControllerId() {
		return iotControllerId;
	}
	public IotVo setIotControllerId(int iotControllerId) {
		this.iotControllerId = iotControllerId;
		return this;
	}
	public String getControllerAlias() {
		return controllerAlias;
	}
	public IotVo setControllerAlias(String controllerAlias) {
		this.controllerAlias = controllerAlias;
		return this;
	}
	public String getControllerMacAddress() {
		return controllerMacAddress;
	}
	public IotVo setControllerMacAddress(String controllerMacAddress) {
		this.controllerMacAddress = controllerMacAddress;
		return this;
	}
	public String getControllerPosition() {
		return controllerPosition;
	}
	public IotVo setControllerPosition(String controllerPosition) {
		this.controllerPosition = controllerPosition;
		return this;
	}
	public int getIotReceiverId() {
		return iotReceiverId;
	}
	public IotVo setIotReceiverId(int iotReceiverId) {
		this.iotReceiverId = iotReceiverId;
		return this;
	}
	public String getReceiverMacAddress() {
		return receiverMacAddress;
	}
	public IotVo setReceiverMacAddress(String receiverMacAddress) {
		this.receiverMacAddress = receiverMacAddress;
		return this;
	}
	public String getReceiverAlias() {
		return receiverAlias;
	}
	public IotVo setReceiverAlias(String receiverAlias) {
		this.receiverAlias = receiverAlias;
		return this;
	}
	public String getReceiverPosition() {
		return receiverPosition;
	}
	public IotVo setReceiverPosition(String receiverPosition) {
		this.receiverPosition = receiverPosition;
		return this;
	}
	public String getIotName() {
		return iotName;
	}
	public IotVo setIotName(String iotName) {
		this.iotName = iotName;
		return this;
	}
	public String getIotGroupName() {
		return iotGroupName;
	}
	public IotVo setIotGroupName(String iotGroupName) {
		this.iotGroupName = iotGroupName;
		return this;
	}
	public String getIotTypeName() {
		return iotTypeName;
	}
	public IotVo setIotTypeName(String iotTypeName) {
		this.iotTypeName = iotTypeName;
		return this;
	}



}
