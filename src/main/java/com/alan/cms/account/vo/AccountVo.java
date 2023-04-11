package com.alan.cms.account.vo;

import java.util.ArrayList;

import com.alan.cms.common.vo.PageVo;

import io.swagger.v3.oas.annotations.media.Schema;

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
@Schema(description = "계정 관련 Vo")
public class AccountVo extends PageVo {
	@Schema(description = "계정 아이디")
	private int accountId;
	@Schema(description = "계정")
	private String account;
	@Schema(description = "계정 세션 아이디")
	private String accountSessionId;
	@Schema(description = "업체 아이디")
	private int companyId;
	@Schema(description = "계정 타입 아이디")
	private int accountTypeId;
	@Schema(description = "계정 비밀번호")
	private String accountPassword;
	@Schema(description = "새 비밀번호")
	private String newPassword;
	@Schema(description = "새 비밀번호 체크")
	private String newPasswordCheck;
	@Schema(description = "계정 이름")
	private String accountName;
	@Schema(description = "계정 전화번호")
	private String accountTel;
	@Schema(description = "계정 이메일")
	private String accountEmail;
	@Schema(description = "로그인 ip")
	private String loginIp;
	@Schema(description = "로그인 장치 타입")
	private String loginDeviceType;
	@Schema(description = "로그인 상태")
	private String loginStatus;
	@Schema(description = "엑세스 토큰")
	private String accessToken;
	@Schema(description = "서버 ip")
	private String serverIp;
	@Schema(description = "언어")
	private String lang;
	@Schema(description = "계정 아이디")
	private String accountTypeCode;
	@Schema(description = "계정 아이디")
	private String accountTypeName;
	@Schema(description = "계정 아이디")
	private String companyName;
	@Schema(description = "계정 아이디")
	private ArrayList<Integer> companyIdList;
	@Schema(description = "계정 아이디")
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
