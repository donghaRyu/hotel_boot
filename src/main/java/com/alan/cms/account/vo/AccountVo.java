package com.alan.cms.account.vo;

import java.util.ArrayList;

import com.alan.cms.common.vo.PageVo;

/**
 * @author 김태경
 * @return none
 * @version 1.0
 * @description 관리자 계정정보 VO 객체
 */
/**
 * @author user
 *
 */
public class AccountVo extends PageVo {

	private int accountId;
	private String account;
	private String accountSessionId;
	private int companyId;
	private int accountTypeId;
	private String accountPassword;
	private String newPassword;
	private String newPasswordCheck;
	private String accountName;
	private String accountTel;
	private String accountEmail;
	private String loginIp;
	private String loginDeviceType;
	private String loginStatus;
	private String accessToken;
	private String serverIp;
	private String lang;
	private String accountTypeCode;
	private String accountTypeName;
	private String companyName;
	private ArrayList<Integer> companyIdList;
	private int companyTypeId;

	public int getAccountId() {
		return accountId;
	}
	public AccountVo setAccountId(int accountId) {
		this.accountId = accountId;
		return this;
	}
	public String getAccount() {
		return account;
	}
	public AccountVo setAccount(String account) {
		this.account = account;
		return this;
	}
	public String getAccountSessionId() {
		return accountSessionId;
	}
	public AccountVo setAccountSessionId(String accountSessionId) {
		this.accountSessionId = accountSessionId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public AccountVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public int getAccountTypeId() {
		return accountTypeId;
	}
	public AccountVo setAccountTypeId(int accountTypeId) {
		this.accountTypeId = accountTypeId;
		return this;
	}
	public String getAccountPassword() {
		return accountPassword;
	}
	public AccountVo setAccountPassword(String accountPassword) {
		this.accountPassword = accountPassword;
		return this;
	}
	public String getNewPassword() {
		return newPassword;
	}
	public AccountVo setNewPassword(String newPassword) {
		this.newPassword = newPassword;
		return this;
	}
	public String getNewPasswordCheck() {
		return newPasswordCheck;
	}
	public AccountVo setNewPasswordCheck(String newPasswordCheck) {
		this.newPasswordCheck = newPasswordCheck;
		return this;
	}
	public String getAccountName() {
		return accountName;
	}
	public AccountVo setAccountName(String accountName) {
		this.accountName = accountName;
		return this;
	}
	public String getAccountTel() {
		return accountTel;
	}
	public AccountVo setAccountTel(String accountTel) {
		this.accountTel = accountTel;
		return this;
	}
	public String getAccountEmail() {
		return accountEmail;
	}
	public AccountVo setAccountEmail(String accountEmail) {
		this.accountEmail = accountEmail;
		return this;
	}
	public String getLoginIp() {
		return loginIp;
	}
	public AccountVo setLoginIp(String loginIp) {
		this.loginIp = loginIp;
		return this;
	}
	public String getLoginDeviceType() {
		return loginDeviceType;
	}
	public AccountVo setLoginDeviceType(String loginDeviceType) {
		this.loginDeviceType = loginDeviceType;
		return this;
	}
	public String getLoginStatus() {
		return loginStatus;
	}
	public AccountVo setLoginStatus(String loginStatus) {
		this.loginStatus = loginStatus;
		return this;
	}
	public String getAccessToken() {
		return accessToken;
	}
	public AccountVo setAccessToken(String accessToken) {
		this.accessToken = accessToken;
		return this;
	}
	public String getServerIp() {
		return serverIp;
	}
	public AccountVo setServerIp(String serverIp) {
		this.serverIp = serverIp;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public AccountVo setLang(String lang) {
		this.lang = lang;
		return this;
	}
	public String getAccountTypeCode() {
		return accountTypeCode;
	}
	public AccountVo setAccountTypeCode(String accountTypeCode) {
		this.accountTypeCode = accountTypeCode;
		return this;
	}
	public String getAccountTypeName() {
		return accountTypeName;
	}
	public AccountVo setAccountTypeName(String accountTypeName) {
		this.accountTypeName = accountTypeName;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public AccountVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public ArrayList<Integer> getCompanyIdList() {
		return companyIdList;
	}
	public AccountVo setCompanyIdList(ArrayList<Integer> companyIdList) {
		this.companyIdList = companyIdList;
		return this;
	}
	public int getCompanyTypeId() {
		return companyTypeId;
	}
	public AccountVo setCompanyTypeId(int companyTypeId) {
		this.companyTypeId = companyTypeId;
		return this;
	}
}
