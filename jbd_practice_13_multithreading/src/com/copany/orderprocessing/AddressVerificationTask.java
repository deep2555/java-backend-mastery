package com.copany.orderprocessing;

public class AddressVerificationTask implements Runnable {

	@Override
	public void run() {
		System.out.println("starting the Address verification...");

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
			return;
		}
		
		System.out.println("Address verification complete !");
	}
}
