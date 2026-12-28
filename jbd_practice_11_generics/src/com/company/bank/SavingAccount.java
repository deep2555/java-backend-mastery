package com.company.bank;

public class SavingAccount extends BankAccount {

	private double balance;

	public SavingAccount(int accountId, String customerName, double balance) {
		super(accountId, customerName);
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "SavingAccount [balance=" + balance + "]";
	}
	
	
}
