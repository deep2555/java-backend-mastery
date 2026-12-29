package com.company.inventory;

public class Product {

	private int productId;
	private String productNAme;
	private double productPrice;

	public Product(int productId, String productNAme, double productPrice) {
		super();
		this.productId = productId;
		this.productNAme = productNAme;
		this.productPrice = productPrice;
	}

	public int getProductId() {
		return productId;
	}

	public String getProductNAme() {
		return productNAme;
	}

	public double getProductPrice() {
		return productPrice;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productNAme=" + productNAme + ", productPrice=" + productPrice
				+ "]";
	}

}
