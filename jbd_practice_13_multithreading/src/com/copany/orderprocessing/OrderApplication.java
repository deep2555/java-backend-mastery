package com.copany.orderprocessing;

public class OrderApplication {

	public static void main(String[] args) {

		PaymentVerificationTask paymentVerificationTask = new PaymentVerificationTask();
		AddressVerificationTask addressVerificationTask = new AddressVerificationTask();
		InventoryVerificationTask inventoryVerificationTask = new InventoryVerificationTask();

		Thread t1 = new Thread(paymentVerificationTask, "payment verification-worker");
		Thread t2 = new Thread(addressVerificationTask, "address verification-worker");
		Thread t3 = new Thread(inventoryVerificationTask, "inventory verification-worker");
		
		long startTime = System.currentTimeMillis();
		
		t1.start();
		t2.start();
		t3.start();
		
		try {
			t1.join();
			t2.join();
			t3.join();
			
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
			return;
		}
		long endTime = System.currentTimeMillis();
		long duration = endTime - startTime;
		System.out.printf("""
				%s%n | %f
				""",
				"order confirm successfully",duration/1000.0);
	}
}
