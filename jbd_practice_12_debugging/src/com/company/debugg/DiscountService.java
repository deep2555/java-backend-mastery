package com.company.debugg;

public class DiscountService {

	public double calculateFinalPrice(double price, int percent) {

		double discount = (price * percent) / 100;
		return price - discount;

	}
}
