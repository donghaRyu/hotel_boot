package com.alan.cms.account.vo;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "계정 인증 관련 Vo")
public class AccountAuthVo {
	@Schema(description = "계정 아이디")
	private int accountId;

	public int getAccountId() {
		return accountId;
	}

	public AccountAuthVo setAccountId(int accountId) {
		this.accountId = accountId;
		return this;
	}

}
