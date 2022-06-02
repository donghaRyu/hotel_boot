package com.alan.cms.manage.vo;

import com.alan.cms.room.vo.RoomVo;

/**
 * @author user
 *
 */
public class ManageVo extends RoomVo {
	private String sortType;
	private String viewType;
	private String rowType;
	public String getSortType() {
		return sortType;
	}
	public ManageVo setSortType(String sortType) {
		this.sortType = sortType;
		return this;
	}
	public String getViewType() {
		return viewType;
	}
	public ManageVo setViewType(String viewType) {
		this.viewType = viewType;
		return this;
	}
	public String getRowType() {
		return rowType;
	}
	public ManageVo setRowType(String rowType) {
		this.rowType = rowType;
		return this;
	}
	@Override
	public String toString() {
		return "ManageVo [sortType=" + sortType + ", viewType=" + viewType + ", rowType=" + rowType + "]";
	}


}
