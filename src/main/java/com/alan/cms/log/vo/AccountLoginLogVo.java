package com.alan.cms.log.vo;

import com.alan.cms.common.vo.PageVo;

public class AccountLoginLogVo extends PageVo{
	private int loginLogId;
	private String account;
	private String accountName;
	private int accountId;
	private String loginActionType;
	private String loginDeviceType;
	private String accessToken;
	private String serverIp;
	private String loginIp;
	private int companyId;
	private int accountTypeId;
	private String accountTypeName;
	private String companyName;

	public int getLoginLogId() {
		return loginLogId;
	}
	public AccountLoginLogVo setLoginLogId(int loginLogId) {
		this.loginLogId = loginLogId;
		return this;
	}
	public String getAccountName() {
		return accountName;
	}
	public AccountLoginLogVo setAccountName(String accountName) {
		this.accountName = accountName;
		return this;
	}
	public String getAccount() {
		return account;
	}
	public AccountLoginLogVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public int getAccountId() {
		return accountId;
	}
	public AccountLoginLogVo setAccountId(int accountId) {
		this.accountId = accountId;
		return this;
	}
	public String getLoginActionType() {
		return loginActionType;
	}
	public AccountLoginLogVo setLoginActionType(String loginActionType) {
		this.loginActionType = loginActionType;
		return this;
	}
	public String getLoginDeviceType() {
		return loginDeviceType;
	}
	public AccountLoginLogVo setLoginDeviceType(String loginDeviceType) {
		this.loginDeviceType = loginDeviceType;
		return this;
	}
	public String getAccessToken() {
		return accessToken;
	}
	public AccountLoginLogVo setAccessToken(String accessToken) {
		this.accessToken = accessToken;
		return this;
	}
	public String getServerIp() {
		return serverIp;
	}
	public AccountLoginLogVo setServerIp(String serverIp) {
		this.serverIp = serverIp;
		return this;
	}
	public String getLoginIp() {
		return loginIp;
	}
	public AccountLoginLogVo setLoginIp(String loginIp) {
		this.loginIp = loginIp;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public AccountLoginLogVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getAccountTypeId() {
		return accountTypeId;
	}
	public AccountLoginLogVo setAccountTypeId(int accountTypeId) {
		this.accountTypeId = accountTypeId;
		return this;
	}
	public String getAccountTypeName() {
		return accountTypeName;
	}
	public AccountLoginLogVo setAccountTypeName(String accountTypeName) {
		this.accountTypeName = accountTypeName;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public AccountLoginLogVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}

}
