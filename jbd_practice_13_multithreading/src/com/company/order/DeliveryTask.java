package com.company.order;

import java.util.concurrent.Callable;

public class DeliveryTask implements Callable<Double> {

	private double distance;

	public DeliveryTask(double distance) {
		this.distance = distance;
	}

	@Override
	public Double call() throws Exception {
		//calculate and return the delivery charges at €2 per kilometer
		System.out.println(Thread.currentThread().getName() + " get delivery charges");
		return  distance * 2;
	}
	
	
}
