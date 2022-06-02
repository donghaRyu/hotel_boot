package com.alan.api.display.vo;

import java.util.ArrayList;

public class ApiIotGroupVo {

	private int iotGroupId;
	private String iotGroupName;
    private String iotGroupCode;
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
