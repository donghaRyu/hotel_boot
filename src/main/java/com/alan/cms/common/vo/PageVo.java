package com.alan.cms.common.vo;

/**
 * @author 김태경
 * @desc 페이징 관련 변수들을 정의한다.
 */
public class PageVo extends DefaultVo {

	private int currPage;
	private int pageRow;
	private int start;
	private int end;
	private int rownum;
	//검색폼
	private String startDate;
	private String endDate;
	private String searchText;

	//locale
	private String lang;


	public int getCurrPage() {
		return currPage;
	}
	public PageVo setCurrPage(int currPage) {
		this.currPage = currPage;
		return this;
	}
	public int getPageRow() {
		return pageRow;
	}
	public PageVo setPageRow(int pageRow) {
		this.pageRow = pageRow;
		return this;
	}
	public int getStart() {
		return start;
	}
	public PageVo setStart(int start) {
		this.start = start;
		return this;
	}
	public int getEnd() {
		return end;
	}
	public PageVo setEnd(int end) {
		this.end = end;
		return this;
	}

	public int getRownum() {
		return rownum;
	}
	public PageVo setRownum(int rownum) {
		this.rownum = rownum;
		return this;
	}
	public String getStartDate() {
		return startDate;
	}
	public PageVo setStartDate(String startDate) {
		this.startDate = startDate;
		return this;
	}
	public String getEndDate() {
		return endDate;
	}
	public PageVo setEndDate(String endDate) {
		this.endDate = endDate;
		return this;
	}
	public String getSearchText() {
		return searchText;
	}
	public PageVo setSearchText(String searchText) {
		this.searchText = searchText;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public PageVo setLang(String lang) {
		this.lang = lang;
		return this;
	}

}
