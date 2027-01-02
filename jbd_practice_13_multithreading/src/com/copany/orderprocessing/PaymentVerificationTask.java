package com.copany.orderprocessing;

public class PaymentVerificationTask implements Runnable {

	@Override
	public void run() {
		System.out.println("starting the payment verification...");

		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
			return;
		}
		
		System.out.println("payment verification complete !");
	}

}
