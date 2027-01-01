package com.company.banking;

public class BankStatementThread extends Thread {

	
	@Override
	public void run() {
		// to process 5 bank statement
		for(int i = 1; i<=5; i++) {
			System.out.println(Thread.currentThread().getName() +" generate statement: "+ i);
		}
	}

	
}
