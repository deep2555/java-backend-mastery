package com.company.racecondition;

public class DepositTask implements Runnable {

	private BankAccount bankAccount;
	private int depositAmount;
	private double noOfDeposit;

	public DepositTask(BankAccount bankAccount, int depositAmount, double noOfDeposit) {
		super();
		this.bankAccount = bankAccount;
		this.depositAmount = depositAmount;
		this.noOfDeposit = noOfDeposit;
	}

	@Override
	public void run() {

		// loop to call bank account deposit number and print how many times deposit

		for (int i = 0; i < noOfDeposit; i++) {
			bankAccount.deposit(depositAmount);
		}
	}

}
