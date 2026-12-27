package com.company.exceptions;

public class OrderProcessor {

	public static void main(String[] args) {
		OrderProcessing processor = new OrderProcessing();
		
		processor.processOrder("500");

		processor.processOrder("ABC");

		processor.processOrder("1000");
	}
}

class OrderProcessing {

	public void processOrder(String amount) {

		System.out.println("inside the process order method");

		try {
			// Phrase into Integer
			int parseInt = Integer.parseInt(amount);
			int serviceCharge = parseInt / 10;

			System.out.println("the order amount is :" + parseInt);
			System.out.println("the service charge amount is :" + serviceCharge);

		} catch (NumberFormatException e) {
			System.out.println("invalid order amount");
		} finally {
			System.out.println("order Process complete");
		}
	}
}
