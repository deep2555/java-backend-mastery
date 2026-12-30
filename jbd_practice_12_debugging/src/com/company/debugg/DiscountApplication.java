package com.company.debugg;

public class DiscountApplication {

	public static void main(String[] args) {

		DiscountService service = new DiscountService();

		double result = service.calculateFinalPrice(1000, 10);

		System.out.println(result);

	}

}
