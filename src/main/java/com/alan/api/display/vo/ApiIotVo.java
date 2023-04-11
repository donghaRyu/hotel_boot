package com.alan.api.display.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 iot 관련 객체")
public class ApiIotVo {

	@Schema(description = "iot 아이디")
	private int iotId;
	@Schema(description = "iot 상태")
    private String iotStatus;
	@Schema(description = "iot 이름")
    private String iotName;
	@Schema(description = "iot 타입 아이디")
    private int iotTypeId;
	@Schema(description = "iot 타입 코드")
    private String iotTypeCode;
	@Schema(description = "iot 타입 이름")
    private String iotTypeName;
	@Schema(description = "iot 타입 속성 이름")
    private String iotTypeAttrCode;
	@Schema(description = "기본 값")
    private int defaultValue;
	@Schema(description = "최댓값")
    private int maxValue;
	@Schema(description = "최솟값")
    private int minValue;
	@Schema(description = "속성 타입")
    private String attrType;
	@Schema(description = "iot 컨트롤러 아이디")
    private int iotControllerId;
	@Schema(description = "컨트롤러 맥주소")
    private String controllerMacAddress;
	@Schema(description = "컨트롤러 위치")
    private String controllerPosition;
	@Schema(description = "iot 리시버 아이디")
    private int iotReceiverId;
	@Schema(description = "리시버 맥주소")
    private String receiverMacAddress;
	@Schema(description = "리시버 위치")
    private String receiverPosition;
	@Schema(description = "iot 그룹 코드")
    private String iotGroupCode;
	@Schema(description = "iot 그룹 아이디")
    private int iotGroupId;

	public int getIotId() {
		return iotId;
	}
	public ApiIotVo setIotId(int iotId) {
		this.iotId = iotId;
		return this;
	}
	public String getIotStatus() {
		return iotStatus;
	}
	public ApiIotVo setIotStatus(String iotStatus) {
		this.iotStatus = iotStatus;
		return this;
	}
	public String getIotName() {
		return iotName;
	}
	public ApiIotVo setIotName(String iotName) {
		this.iotName = iotName;
		return this;
	}
	public int getIotTypeId() {
		return iotTypeId;
	}
	public ApiIotVo setIotTypeId(int iotTypeId) {
		this.iotTypeId = iotTypeId;
		return this;
	}
	public String getIotTypeCode() {
		return iotTypeCode;
	}
	public ApiIotVo setIotTypeCode(String iotTypeCode) {
		this.iotTypeCode = iotTypeCode;
		return this;
	}
	public String getIotTypeName() {
		return iotTypeName;
	}
	public ApiIotVo setIotTypeName(String iotTypeName) {
		this.iotTypeName = iotTypeName;
		return this;
	}
	public String getIotTypeAttrCode() {
		return iotTypeAttrCode;
	}
	public ApiIotVo setIotTypeAttrCode(String iotTypeAttrCode) {
		this.iotTypeAttrCode = iotTypeAttrCode;
		return this;
	}
	public int getDefaultValue() {
		return defaultValue;
	}
	public ApiIotVo setDefaultValue(int defaultValue) {
		this.defaultValue = defaultValue;
		return this;
	}
	public int getMaxValue() {
		return maxValue;
	}
	public ApiIotVo setMaxValue(int maxValue) {
		this.maxValue = maxValue;
		return this;
	}
	public int getMinValue() {
		return minValue;
	}
	public ApiIotVo setMinValue(int minValue) {
		this.minValue = minValue;
		return this;
	}
	public String getAttrType() {
		return attrType;
	}
	public ApiIotVo setAttrType(String attrType) {
		this.attrType = attrType;
		return this;
	}
	public int getIotControllerId() {
		return iotControllerId;
	}
	public ApiIotVo setIotControllerId(int iotControllerId) {
		this.iotControllerId = iotControllerId;
		return this;
	}
	public String getControllerMacAddress() {
		return controllerMacAddress;
	}
	public ApiIotVo setControllerMacAddress(String controllerMacAddress) {
		this.controllerMacAddress = controllerMacAddress;
		return this;
	}
	public String getControllerPosition() {
		return controllerPosition;
	}
	public ApiIotVo setControllerPosition(String controllerPosition) {
		this.controllerPosition = controllerPosition;
		return this;
	}
	public int getIotReceiverId() {
		return iotReceiverId;
	}
	public ApiIotVo setIotReceiverId(int iotReceiverId) {
		this.iotReceiverId = iotReceiverId;
		return this;
	}
	public String getReceiverMacAddress() {
		return receiverMacAddress;
	}
	public ApiIotVo setReceiverMacAddress(String receiverMacAddress) {
		this.receiverMacAddress = receiverMacAddress;
		return this;
	}
	public String getReceiverPosition() {
		return receiverPosition;
	}
	public ApiIotVo setReceiverPosition(String receiverPosition) {
		this.receiverPosition = receiverPosition;
		return this;
	}
	public String getIotGroupCode() {
		return iotGroupCode;
	}
	public ApiIotVo setIotGroupCode(String iotGroupCode) {
		this.iotGroupCode = iotGroupCode;
		return this;
	}
	public int getIotGroupId() {
		return iotGroupId;
	}
	public ApiIotVo setIotGroupId(int iotGroupId) {
		this.iotGroupId = iotGroupId;
		return this;
	}
}

