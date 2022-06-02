package com.alan.cms.menu.dao;

import java.sql.SQLException;
import java.util.ArrayList;

import com.alan.cms.menu.vo.MenuVo;

/**
 * @author 김태경
 * @return MenuVo 또는 ArrayList<MenuVo> 또는 업데이트 성공 실패 결과 리턴
 * @version 1.0
 * @description MenuMapper.xml 에서 구현해야 하는 인터페이스
 */
public interface MenuDao {
	public abstract MenuVo selectMenu(MenuVo menuVo) throws SQLException;
	public abstract int updateMenu(MenuVo menuVo) throws SQLException;
	public abstract int updateMenuList(ArrayList<MenuVo> menuVoList) throws SQLException;
	public abstract ArrayList<MenuVo> selectMenuListByAccountType(MenuVo menuVo) throws SQLException;
	public abstract int selectMenuListCount(MenuVo menuVo) throws SQLException;
	public abstract ArrayList<MenuVo> selectMenuList(MenuVo menuVo) throws SQLException;
	public abstract int deleteMenu(MenuVo menuVo) throws SQLException;
	public abstract int deleteMenuList(ArrayList<MenuVo> menuVoList) throws SQLException;
	public abstract ArrayList<MenuVo> selectSubMenuList(MenuVo menuVo) throws SQLException;
	public abstract ArrayList<MenuVo> selectRootMenuList(MenuVo menuVo) throws SQLException;
	public abstract int insertMenu(MenuVo menuVo) throws SQLException;
	public abstract int updateOrderIdDecreaseByOrderId(MenuVo menuVo) throws SQLException;
	public abstract int updateOrderIdIncreaseByOrderId(MenuVo menuVo) throws SQLException;
}
