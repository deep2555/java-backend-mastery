package com.company.order;

import java.util.concurrent.Callable;

public class TaxTask implements Callable<Double> {

	private double orderAmount;

	public TaxTask(double orderAmount) {
		super();
		this.orderAmount = orderAmount;
	}

	@Override
	public Double call() throws Exception {
		System.out.println(Thread.currentThread().getName() + " get tax on order");

		return orderAmount * 19 / 100;
	}

}
