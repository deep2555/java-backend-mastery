package com.copany.orderprocessing;

public class InventoryVerificationTask implements Runnable{

	@Override
	public void run() {
		System.out.println("starting the Inventory verification...");

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
			return;
		}
		
		System.out.println("Inventory verification complete !");
	}
}
