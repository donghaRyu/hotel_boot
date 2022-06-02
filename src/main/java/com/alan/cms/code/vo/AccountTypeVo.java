package com.alan.cms.code.vo;

import com.alan.cms.common.vo.DefaultVo;

public class AccountTypeVo extends DefaultVo{

	private int accountTypeId;
	private int accountId;
	private String accountTypeCode;
	private String accountTypeName;
	private String accountTypeNameDefault;
	private String accountTypeNameKo;
	private String accountTypeNameUs;
	private String accountTypeNameCn;
	private String accountTypeNameJp;
	private String lang;

	public int getAccountTypeId() {
		return accountTypeId;
	}
	public AccountTypeVo setAccountTypeId(int accountTypeId) {
		this.accountTypeId = accountTypeId;
		return this;
	}
	public int getAccountId() {
		return accountId;
	}
	public AccountTypeVo setAccountId(int accountId) {
		this.accountId = accountId;
		return this;
	}
	public String getAccountTypeCode() {
		return accountTypeCode;
	}
	public AccountTypeVo setAccountTypeCode(String accountTypeCode) {
		this.accountTypeCode = accountTypeCode;
		return this;
	}
	public String getAccountTypeName() {
		return accountTypeName;
	}
	public AccountTypeVo setAccountTypeName(String accountTypeName) {
		this.accountTypeName = accountTypeName;
		return this;
	}
	public String getAccountTypeNameDefault() {
		return accountTypeNameDefault;
	}
	public AccountTypeVo setAccountTypeNameDefault(String accountTypeNameDefault) {
		this.accountTypeNameDefault = accountTypeNameDefault;
		return this;
	}
	public String getAccountTypeNameKo() {
		return accountTypeNameKo;
	}
	public AccountTypeVo setAccountTypeNameKo(String accountTypeNameKo) {
		this.accountTypeNameKo = accountTypeNameKo;
		return this;
	}
	public String getAccountTypeNameUs() {
		return accountTypeNameUs;
	}
	public AccountTypeVo setAccountTypeNameUs(String accountTypeNameUs) {
		this.accountTypeNameUs = accountTypeNameUs;
		return this;
	}
	public String getAccountTypeNameCn() {
		return accountTypeNameCn;
	}
	public AccountTypeVo setAccountTypeNameCn(String accountTypeNameCn) {
		this.accountTypeNameCn = accountTypeNameCn;
		return this;
	}
	public String getAccountTypeNameJp() {
		return accountTypeNameJp;
	}
	public AccountTypeVo setAccountTypeNameJp(String accountTypeNameJp) {
		this.accountTypeNameJp = accountTypeNameJp;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public AccountTypeVo setLang(String lang) {
		this.lang = lang;
		return this;
	}
}
