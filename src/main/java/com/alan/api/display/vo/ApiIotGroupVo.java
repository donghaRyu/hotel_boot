package com.alan.api.display.vo;

import java.util.ArrayList;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "모바일 앱 iot 그룹 관련 객체")
public class ApiIotGroupVo {

	@Schema(description = "iot 그룹 아이디")
	private int iotGroupId;
	@Schema(description = "iot 그룹 이름")
	private String iotGroupName;
	@Schema(description = "iot 그룹 코드")
    private String iotGroupCode;
	@Schema(description = "iot 그룹 리스트")
    private ArrayList<ApiIotVo> iotList;

	public int getIotGroupId() {
		return iotGroupId;
	}
	public ApiIotGroupVo setIotGroupId(int iotGroupId) {
		this.iotGroupId = iotGroupId;
		return this;
	}
	public String getIotGroupName() {
		return iotGroupName;
	}
	public ApiIotGroupVo setIotGroupName(String iotGroupName) {
		this.iotGroupName = iotGroupName;
		return this;
	}
	public String getIotGroupCode() {
		return iotGroupCode;
	}
	public ApiIotGroupVo setIotGroupCode(String iotGroupCode) {
		this.iotGroupCode = iotGroupCode;
		return this;
	}
	public ArrayList<ApiIotVo> getIotList() {
		return iotList;
	}
	public ApiIotGroupVo setIotList(ArrayList<ApiIotVo> iotList) {
		this.iotList = iotList;
		return this;
	}



}
