package com.company.order;

import java.util.concurrent.Callable;

public class DiscountTask implements Callable<Double> {

	private double orderAmount;

	public DiscountTask(double orderAmount) {
		super();
		this.orderAmount = orderAmount;
	}

	@Override
	public Double call() throws Exception {
		// calculate and return a 10% discount on the order amount.
		System.out.println(Thread.currentThread().getName() + " get discount on order");
		double discount = orderAmount * 10 / 100;
		
		return discount;
	}

}
