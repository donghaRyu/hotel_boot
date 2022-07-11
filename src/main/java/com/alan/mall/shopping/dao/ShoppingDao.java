package com.alan.mall.shopping.dao;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.alan.mall.shopping.vo.CategoryVo;
import com.alan.mall.shopping.vo.OrderDetailVo;
import com.alan.mall.shopping.vo.OrderVo;
import com.alan.mall.shopping.vo.ProductVo;

public interface ShoppingDao {
	
	public CategoryVo selectCategory(CategoryVo categoryVo) throws SQLException;
	public ArrayList<CategoryVo> selectCategoryList(CategoryVo categoryVo) throws SQLException;
	public int selectCategoryListCount(CategoryVo categoryVo) throws SQLException;
	public int insertCategory(CategoryVo categoryVo) throws SQLException;
	public int updateCategory(CategoryVo categoryVo) throws SQLException;
	public int deleteCategory(CategoryVo categoryVo) throws SQLException;
	public int deleteCategoryList(ArrayList<CategoryVo> categoryVoList) throws SQLException;
	
	public ArrayList<CategoryVo> selectCategoryIdListByCompanyId(CategoryVo categoryVo) throws SQLException;
	
	public ProductVo selectProduct(ProductVo productVo) throws SQLException;
	public ArrayList<ProductVo> selectProductList(ProductVo productVo) throws SQLException;
	public int selectProductListCount(ProductVo productVo) throws SQLException;
	public int insertProduct(ProductVo productVo) throws SQLException;
	public int updateProduct(ProductVo productVo) throws SQLException;
	public int deleteProduct(ProductVo productVo) throws SQLException;
	public int deleteProductList(ArrayList<ProductVo> productVoList) throws SQLException;
	
	public ArrayList<OrderDetailVo> selectOrderDetailList(OrderDetailVo orderDetailVo) throws SQLException;
	public int selectOrderDetailListCount(OrderDetailVo orderDetailVo) throws SQLException;
	public ArrayList<OrderVo> selectOrderList(OrderVo orderVo) throws SQLException;
	public int selectOrderListCount(OrderVo orderVo) throws SQLException;
	public int updateOrder(OrderVo orderVo) throws SQLException;
}
