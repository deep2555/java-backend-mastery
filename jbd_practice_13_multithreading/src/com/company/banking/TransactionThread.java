package com.company.banking;

public class TransactionThread extends Thread{

	@Override
	public void run() {
		// to process 5 transaction 
		
		for(int i = 1; i <= 5; i++) {
			System.out.println(Thread.currentThread().getName() +" process transaction: "+ i);
		}
	}

	
}
