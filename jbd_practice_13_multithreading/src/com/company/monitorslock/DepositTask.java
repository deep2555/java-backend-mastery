package com.company.monitorslock;

public class DepositTask implements Runnable {

	private BankAccount bankAccount;
	private final int  noOfTransaction;
	
	public DepositTask(BankAccount bankAccount, int noOfTransaction) {
		super();
		this.bankAccount = bankAccount;
		this.noOfTransaction = noOfTransaction;
	}


	@Override
	public void run() {
		//perform 100,000 deposits of €1 each.
		for(int i = 0; i< noOfTransaction; i++) {
			bankAccount.deposit(1);
		}
		
	}

}
