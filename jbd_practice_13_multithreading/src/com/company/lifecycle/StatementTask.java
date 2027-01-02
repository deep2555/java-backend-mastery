package com.company.lifecycle;

public class StatementTask implements Runnable {

	@Override
	public void run() {

		System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getState());
		System.out.println("Generating the Bank Statement");

		try {
			Thread.sleep(3000);

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
			return;
		}

		System.out.println("generating the summary report");
	}

}
