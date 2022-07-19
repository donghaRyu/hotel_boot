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
	
	CategoryVo selectCategory(CategoryVo categoryVo) throws SQLException;
	ArrayList<CategoryVo> selectCategoryList(CategoryVo categoryVo) throws SQLException;
	int selectCategoryListCount(CategoryVo categoryVo) throws SQLException;
	int insertCategory(CategoryVo categoryVo) throws SQLException;
	int updateCategory(CategoryVo categoryVo) throws SQLException;
	int deleteCategory(CategoryVo categoryVo) throws SQLException;
	int deleteCategoryList(ArrayList<CategoryVo> categoryVoList) throws SQLException;
	
	ArrayList<CategoryVo> selectCategoryIdListByCompanyId(CategoryVo categoryVo) throws SQLException;
	
	ProductVo selectProduct(ProductVo productVo) throws SQLException;
	ArrayList<ProductVo> selectProductList(ProductVo productVo) throws SQLException;
	int selectProductListCount(ProductVo productVo) throws SQLException;
	int insertProduct(ProductVo productVo) throws SQLException;
	int updateProduct(ProductVo productVo) throws SQLException;
	int deleteProduct(ProductVo productVo) throws SQLException;
	int deleteProductList(ArrayList<ProductVo> productVoList) throws SQLException;
	
	ArrayList<OrderDetailVo> selectOrderDetailList(OrderDetailVo orderDetailVo) throws SQLException;
	int selectOrderDetailListCount(OrderDetailVo orderDetailVo) throws SQLException;
	ArrayList<OrderVo> selectOrderList(OrderVo orderVo) throws SQLException;
	int selectOrderListCount(OrderVo orderVo) throws SQLException;
	int updateOrder(OrderVo orderVo) throws SQLException;
}
