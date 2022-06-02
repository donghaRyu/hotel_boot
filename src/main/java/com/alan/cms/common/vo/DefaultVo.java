package com.alan.cms.common.vo;

import java.util.Date;

public class DefaultVo {
	private Date registerDate;
	private Date updateDate;
	private String useYn;

	public Date getRegisterDate() {
		return registerDate;
	}
	public DefaultVo setRegisterDate(Date registerDate) {
		this.registerDate = registerDate;
		return this;
	}
	public Date getUpdateDate() {
		return updateDate;
	}
	public DefaultVo setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
		return this;
	}
	public String getUseYn() {
		return useYn;
	}
	public DefaultVo setUseYn(String useYn) {
		this.useYn = useYn;
		return this;
	}
}
