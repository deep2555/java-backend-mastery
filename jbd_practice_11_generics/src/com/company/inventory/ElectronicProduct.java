package com.company.inventory;

public class ElectronicProduct extends Product {

	private int warrentyMonths;

	public ElectronicProduct(int productId, String productNAme, double productPrice, int warrentyMonths) {
		super(productId, productNAme, productPrice);
		this.warrentyMonths = warrentyMonths;
	}

	public int getWarrentyMonths() {
		return warrentyMonths;
	}

	@Override
	public String toString() {
		return "ElectronicProduct [warrentyMonths=" + warrentyMonths + "]";
	}

	
}
