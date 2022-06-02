package com.alan.cms.common.vo;

import java.util.ArrayList;

public class TreeVo<T> extends PageVo {

	private int id;
	private boolean checked;
	private String text;
	private ArrayList<T> children;
	private int primaryKey;
	private boolean hasChildren;
	private String imageCssClass;
	private String icon;

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public boolean isChecked() {
		return checked;
	}
	public void setChecked(boolean checked) {
		this.checked = checked;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public ArrayList<T> getChildren() {
		return children;
	}
	public void setChildren(ArrayList<T> children) {
		this.children = children;
	}
	public int getPrimaryKey() {
		return primaryKey;
	}
	public void setPrimaryKey(int primaryKey) {
		this.primaryKey = primaryKey;
	}
	public boolean isHasChildren() {
		return hasChildren;
	}
	public void setHasChildren(boolean hasChildren) {
		this.hasChildren = hasChildren;
	}
	public String getImageCssClass() {
		return imageCssClass;
	}
	public void setImageCssClass(String imageCssClass) {
		this.imageCssClass = imageCssClass;
	}
	public String getIcon() {
		return icon;
	}
	public void setIcon(String icon) {
		this.icon = icon;
	}
}
