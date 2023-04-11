package com.alan.mall.shopping.vo;

import io.swagger.v3.oas.annotations.media.Schema;

public class ProductVo extends CategoryVo{
	@Schema(description = "상품 아이디")
	private int productId = 0;
	@Schema(description = "상품 이름(기본)")
	private String productNameDefault = "";
	@Schema(description = "상품 이름(한글)")
	private String productNameKo = "";
	@Schema(description = "상품 이름(영어)")
	private String productNameUs = "";
	@Schema(description = "상품 이름(중어)")
	private String productNameCn = "";
	@Schema(description = "상품 이름(일어)")
	private String productNameJp = "";
	@Schema(description = "상품 상세정보(기본)")
	private String productDetailDefault = "";
	@Schema(description = "상품 상세정보(한글)")
	private String productDetailKo = "";
	@Schema(description = "상품 상세정보(영어)")
	private String productDetailUs = "";
	@Schema(description = "상품 상세정보(중어)")
	private String productDetailCn = "";
	@Schema(description = "상품 상세정보(일어)")
	private String productDetailJp = "";
	@Schema(description = "상품 가격")
	private int productPrice = 0;
	@Schema(description = "상품 재고")
	private int productStock = 0;
	@Schema(description = "상품 매진 여부")
	private String productSoldOutYn = "";
	@Schema(description = "상품 이미지")
	private String productImg = "";
	
	//multi lang을 위한 alias
	@Schema(description = "상품 이름")
	private String productName = "";
	@Schema(description = "상품 코드")
	private String productCode = "";
	
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductNameDefault() {
		return productNameDefault;
	}
	public void setProductNameDefault(String productNameDefault) {
		this.productNameDefault = productNameDefault;
	}
	public String getProductNameKo() {
		return productNameKo;
	}
	public void setProductNameKo(String productNameKo) {
		this.productNameKo = productNameKo;
	}
	public String getProductNameUs() {
		return productNameUs;
	}
	public void setProductNameUs(String productNameUs) {
		this.productNameUs = productNameUs;
	}
	public String getProductNameCn() {
		return productNameCn;
	}
	public void setProductNameCn(String productNameCn) {
		this.productNameCn = productNameCn;
	}
	public String getProductNameJp() {
		return productNameJp;
	}
	public void setProductNameJp(String productNameJp) {
		this.productNameJp = productNameJp;
	}
	public String getProductDetailDefault() {
		return productDetailDefault;
	}
	public void setProductDetailDefault(String productDetailDefault) {
		this.productDetailDefault = productDetailDefault;
	}
	public String getProductDetailKo() {
		return productDetailKo;
	}
	public void setProductDetailKo(String productDetailKo) {
		this.productDetailKo = productDetailKo;
	}
	public String getProductDetailUs() {
		return productDetailUs;
	}
	public void setProductDetailUs(String productDetailUs) {
		this.productDetailUs = productDetailUs;
	}
	public String getProductDetailCn() {
		return productDetailCn;
	}
	public void setProductDetailCn(String productDetailCn) {
		this.productDetailCn = productDetailCn;
	}
	public String getProductDetailJp() {
		return productDetailJp;
	}
	public void setProductDetailJp(String productDetailJp) {
		this.productDetailJp = productDetailJp;
	}
	public int getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(int productPrice) {
		this.productPrice = productPrice;
	}
	public int getProductStock() {
		return productStock;
	}
	public void setProductStock(int productStock) {
		this.productStock = productStock;
	}
	public String getProductSoldOutYn() {
		return productSoldOutYn;
	}
	public void setProductSoldOutYn(String productSoldOutYn) {
		this.productSoldOutYn = productSoldOutYn;
	}
	public String getProductImg() {
		return productImg;
	}
	public void setProductImg(String productImg) {
		this.productImg = productImg;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getProductCode() {
		return productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
	@Override
	public String toString() {
		return "ProductVo [productId=" + productId + ", productNameDefault=" + productNameDefault + ", productNameKo="
				+ productNameKo + ", productNameUs=" + productNameUs + ", productNameCn=" + productNameCn
				+ ", productNameJp=" + productNameJp + ", productDetailDefault=" + productDetailDefault
				+ ", productDetailKo=" + productDetailKo + ", productDetailUs=" + productDetailUs + ", productDetailCn="
				+ productDetailCn + ", productDetailJp=" + productDetailJp + ", productPrice=" + productPrice
				+ ", productStock=" + productStock + ", productSoldOutYn=" + productSoldOutYn + ", productImg="
				+ productImg + ", productName=" + productName + ", productCode=" + productCode + "]";
	}

	
}
