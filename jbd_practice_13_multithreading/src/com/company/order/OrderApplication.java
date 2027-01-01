package com.company.order;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class OrderApplication {

	public static void main(String[] args) {

		double Orderamount = 1000;
		double distance = 15;

		DiscountTask discountTask = new DiscountTask(Orderamount);
		DeliveryTask deliveryTask = new DeliveryTask(distance);
		TaxTask task = new TaxTask(Orderamount);

		FutureTask<Double> futureTask1 = new FutureTask<>(discountTask);
		FutureTask<Double> futureTask2 = new FutureTask<>(deliveryTask);
		FutureTask<Double> futureTask3 = new FutureTask<>(task);

		Thread t1 = new Thread(futureTask1, "Discount-Worker");
		Thread t2 = new Thread(futureTask2, "Delivery-Worker");
		Thread t3 = new Thread(futureTask3, "Tax-Worker");

		t1.start();
		t2.start();
		t3.start();

		try {
			Double discount = futureTask1.get();
			Double deliveryCh = futureTask2.get();
			Double taxCharge = futureTask3.get();

			double finalAmount = Orderamount - discount + deliveryCh + taxCharge;

			System.out.println("------------summary --------------");
			System.out.printf("""
					Original Amount: %.2f
					Discount: %.2f
					Delivery Charges: %.2f
					Tax: %.2f
					Final Amount: %.2f
					""", Orderamount, discount, deliveryCh, taxCharge, finalAmount);

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
