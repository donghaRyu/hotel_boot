package com.alan.mall.shopping.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.mall.shopping.vo.CategoryVo;
import com.alan.mall.shopping.vo.OrderDetailVo;
import com.alan.mall.shopping.vo.OrderVo;
import com.alan.mall.shopping.vo.ProductVo;

public interface ShoppingService {
	public HashMap<String, Object> getCategoryList(CategoryVo categoryVo, Locale locale) throws Exception;
	public HashMap<String, Object> getCategory(CategoryVo categoryVo, Locale locale) throws Exception;
	public HashMap<String, Object> insertCategory(CategoryVo categoryVo,Locale locale) throws Exception;
	public HashMap<String, Object> updateCategory(CategoryVo categoryVo, Locale locale) throws Exception;
	public HashMap<String, Object> removeCategory(CategoryVo categoryVo, Locale locale) throws Exception;
	public HashMap<String, Object> removeCategoryList(ArrayList<CategoryVo> categoryVoList, Locale locale) throws Exception;
	
	public HashMap<String, Object> getProductList(ProductVo productVo, Locale locale) throws Exception;
	public HashMap<String, Object> getProduct(ProductVo productVo, Locale locale) throws Exception;
	public HashMap<String, Object> insertProduct(ProductVo productVo, Locale locale) throws Exception;
	public HashMap<String, Object> updateProduct(ProductVo productVo, Locale locale) throws Exception;
	public HashMap<String, Object> removeProduct(ProductVo productVo, Locale locale) throws Exception;
	public HashMap<String, Object> removeProductList(ArrayList<ProductVo> productVoList, Locale locale) throws Exception;
	
	public HashMap<String, Object> getProductCategoryInfoByCompanyId(ProductVo productVo, Locale locale) throws Exception;
	
	public HashMap<String, Object> getOrderList(OrderVo orderVo, Locale locale) throws Exception;
	public HashMap<String, Object> getOrderDetail(OrderDetailVo orderDetailVo, Locale locale) throws Exception;
	public HashMap<String, Object> updateOrder(OrderVo orderVo, Locale locale) throws Exception;
	
}
