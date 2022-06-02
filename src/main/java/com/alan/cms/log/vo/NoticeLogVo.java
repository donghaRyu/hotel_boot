package com.alan.cms.log.vo;

import com.alan.cms.common.vo.PageVo;

public class NoticeLogVo extends PageVo {

	private int noticeLogId;
	private int companyId;
	private String companyName;
	private String noticeType;
	private int accountId;
	private String accountName;
	private String messageKo;
	private String messageUs;
	private String messageCn;
	private String messageJp;


	public int getNoticeLogId() {
		return noticeLogId;
	}
	public NoticeLogVo setNoticeLogId(int noticeLogId) {
		this.noticeLogId = noticeLogId;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public NoticeLogVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	public String getCompanyName() {
		return companyName;
	}
	public NoticeLogVo setCompanyName(String companyName) {
		this.companyName = companyName;
		return this;
	}
	public String getNoticeType() {
		return noticeType;
	}
	public NoticeLogVo setNoticeType(String noticeType) {
		this.noticeType = noticeType;
		return this;
	}
	public int getAccountId() {
		return accountId;
	}
	public NoticeLogVo setAccountId(int accountId) {
		this.accountId = accountId;
		return this;
	}
	public String getAccountName() {
		return accountName;
	}
	public NoticeLogVo setAccountName(String accountName) {
		this.accountName = accountName;
		return this;
	}
	public String getMessageKo() {
		return messageKo;
	}
	public NoticeLogVo setMessageKo(String messageKo) {
		this.messageKo = messageKo;
		return this;
	}
	public String getMessageUs() {
		return messageUs;
	}
	public NoticeLogVo setMessageUs(String messageUs) {
		this.messageUs = messageUs;
		return this;
	}
	public String getMessageCn() {
		return messageCn;
	}
	public NoticeLogVo setMessageCn(String messageCn) {
		this.messageCn = messageCn;
		return this;
	}
	public String getMessageJp() {
		return messageJp;
	}
	public NoticeLogVo setMessageJp(String messageJp) {
		this.messageJp = messageJp;
		return this;
	}

}
