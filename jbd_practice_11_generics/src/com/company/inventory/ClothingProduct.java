package com.company.inventory;

public class ClothingProduct extends Product {


	private String size;

	public ClothingProduct(int productId, String productNAme, double productPrice, String size) {
		super(productId, productNAme, productPrice);
		this.size = size;
	}

	public String getSize() {
		return size;
	}

	@Override
	public String toString() {
		return "ClothingProduct [size=" + size + "]";
	}
	
	
	
}
