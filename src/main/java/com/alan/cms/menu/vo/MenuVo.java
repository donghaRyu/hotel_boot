package com.alan.cms.menu.vo;

import java.util.ArrayList;

import com.alan.cms.common.vo.PageVo;

/**
 * @author 김태경
 * @return none
 * @version 1.0
 * @description 관리자 메뉴 관련 VO 객체
 */
public class MenuVo extends PageVo {
	private 		int 		menuId;
	private 		int 		menuSort;
	private 		String 		menuLink;
	private 		String 		name;
	private 		String 		nameDefault;
	private 		String 		nameKo;
	private 		String 		nameJp;
	private 		String 		nameUs;
	private 		String 		nameCn;
	private 		int 		groupId;
	private 		int 		parentId;
	private 		int 		menuOrderId;
	private			int			beforeMenuOrderId;
	private 		int 		menuDept;
	private 		String		accountTypeIdList;
	private			int			accountLevel;
	private 		int 		accountTypeId;
	private			String 		lang;
	private			int			companyId; //companyTypeId -> companyId 메뉴 권한 이유로 변경 22.06.16
	private			String		companyIdList;
	private 		ArrayList<MenuVo>		orderIdList;
	private 		ArrayList<String>		orderIdListSeq;


	public int getMenuId() {
		return menuId;
	}
	public MenuVo setMenuId(int menuId) {
		this.menuId = menuId;
		return this;
	}
	public int getMenuSort() {
		return menuSort;
	}
	public MenuVo setMenuSort(int menuSort) {
		this.menuSort = menuSort;
		return this;
	}
	public String getMenuLink() {
		return menuLink;
	}
	public MenuVo setMenuLink(String menuLink) {
		this.menuLink = menuLink;
		return this;
	}
	public String getName() {
		return name;
	}
	public MenuVo setName(String name) {
		this.name = name;
		return this;
	}
	public String getNameDefault() {
		return nameDefault;
	}
	public MenuVo setNameDefault(String nameDefault) {
		this.nameDefault = nameDefault;
		return this;
	}
	public String getNameKo() {
		return nameKo;
	}
	public MenuVo setNameKo(String nameKo) {
		this.nameKo = nameKo;
		return this;
	}
	public String getNameJp() {
		return nameJp;
	}
	public MenuVo setNameJp(String nameJp) {
		this.nameJp = nameJp;
		return this;
	}
	public String getNameUs() {
		return nameUs;
	}
	public MenuVo setNameUs(String nameUs) {
		this.nameUs = nameUs;
		return this;
	}
	public String getNameCn() {
		return nameCn;
	}
	public MenuVo setNameCn(String nameCn) {
		this.nameCn = nameCn;
		return this;
	}
	public int getGroupId() {
		return groupId;
	}
	public MenuVo setGroupId(int groupId) {
		this.groupId = groupId;
		return this;
	}
	public int getParentId() {
		return parentId;
	}
	public MenuVo setParentId(int parentId) {
		this.parentId = parentId;
		return this;
	}
	public int getMenuOrderId() {
		return menuOrderId;
	}
	public MenuVo setMenuOrderId(int menuOrderId) {
		this.menuOrderId = menuOrderId;
		return this;
	}
	public int getBeforeMenuOrderId() {
		return beforeMenuOrderId;
	}
	public MenuVo setBeforeMenuOrderId(int beforeMenuOrderId) {
		this.beforeMenuOrderId = beforeMenuOrderId;
		return this;
	}
	public int getMenuDept() {
		return menuDept;
	}
	public MenuVo setMenuDept(int menuDept) {
		this.menuDept = menuDept;
		return this;
	}
	public String getAccountTypeIdList() {
		return accountTypeIdList;
	}
	public MenuVo setAccountTypeIdList(String accountTypeIdList) {
		this.accountTypeIdList = accountTypeIdList;
		return this;
	}
	public int getAccountLevel() {
		return accountLevel;
	}
	public MenuVo setAccountLevel(int accountLevel) {
		this.accountLevel = accountLevel;
		return this;
	}
	public int getAccountTypeId() {
		return accountTypeId;
	}
	public MenuVo setAccountTypeId(int accountTypeId) {
		this.accountTypeId = accountTypeId;
		return this;
	}
	public String getLang() {
		return lang;
	}
	public MenuVo setLang(String lang) {
		this.lang = lang;
		return this;
	}
	public int getCompanyId() {
		return companyId;
	}
	public MenuVo setCompanyId(int companyId) {
		this.companyId = companyId;
		return this;
	}
	
	public String getCompanyIdList() {
		return companyIdList;
	}
	public void setCompanyIdList(String companyIdList) {
		this.companyIdList = companyIdList;
	}
	public ArrayList<MenuVo> getOrderIdList() {
		return orderIdList;
	}
	public void setOrderIdList(ArrayList<MenuVo> orderIdList) {
		this.orderIdList = orderIdList;
	}
	public ArrayList<String> getOrderIdListSeq() {
		return orderIdListSeq;
	}
	public void setOrderIdListSeq(ArrayList<String> orderIdListSeq) {
		this.orderIdListSeq = orderIdListSeq;
	}
}
