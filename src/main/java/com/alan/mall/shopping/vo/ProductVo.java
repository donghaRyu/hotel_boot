package com.alan.mall.shopping.vo;

public class ProductVo extends CategoryVo{
	private int productId = 0;
	private String productNameDefault = "";
	private String productNameKo = "";
	private String productNameUs = "";
	private String productNameCn = "";
	private String productNameJp = "";
	private String productDetailDefault = "";
	private String productDetailKo = "";
	private String productDetailUs = "";
	private String productDetailCn = "";
	private String productDetailJp = "";
	private int productPrice = 0;
	private int productStock = 0;
	private String productSoldOutYn = "";
	private String productImg = "";
	
	//multi lang을 위한 alias
	private String productName = "";
	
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
