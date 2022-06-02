package com.alan.cms.log.vo;

import java.util.Date;

import com.alan.cms.common.vo.PageVo;

public class ClientNotiLogVo extends PageVo{
	private int clientNotiLogId;
	private String clientNotiType;
	private int clientId;
	private String clientName;
	private int companyId;
	private String companyName;
	private Date registerDate;
	private String clientMacAddress;

	public int getClientNotiLogId() {
		return clientNotiLogId;
	}
	public ClientNotiLogVo setClientNotiLogId(int clientNotiLogId) {
		this.clientNotiLogId = clientNotiLogId;
		return this;
	}
	public String getClientNotiType() {
		return clientNotiType;
	}
	public ClientNotiLogVo setClientNotiType(String clientNotiType) {
		this.clientNotiType = clientNotiType;
		return this;
	}
	public int getClientId() {
		return clientId;
	}
	public ClientNotiLogVo setClientId(int clientId) {
		this.clientId = clientId;
		return this;
	}
	public String getClientName() {
		return clientName;
	}
	public ClientNotiLogVo setClientName(String clientName) {
		this.clientName = clientName;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public ClientNotiLogVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public ClientNotiLogVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public Date getRegisterDate() {
		return registerDate;
	}
	public ClientNotiLogVo setRegisterDate(Date registerDate) {
		this.registerDate = registerDate;
		return this;
	}
	public String getClientMacAddress() {
		return clientMacAddress;
	}
	public ClientNotiLogVo setClientMacAddress(String clientMacAddress) {
		this.clientMacAddress = clientMacAddress;
		return this;
	}
}
