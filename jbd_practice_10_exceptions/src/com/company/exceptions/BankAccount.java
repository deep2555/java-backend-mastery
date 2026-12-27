package com.company.exceptions;

public class BankAccount {

	private double balance;

	public BankAccount(double balance) {
		this.balance = balance;
	}

	public void withdraw(double amount) throws Exception {

		if (amount <= 0) {
			throw new Exception("invalid amount");
		}

		else if (amount > balance) {
			throw new Exception(" amount cannot be acceed");
		}

		else {
			balance = balance - amount;
			System.out.println("amount deduct from balance successfully");
			System.out.println("remaning balance is:" + balance);
		}
	}

	public double getBalance() {
		System.out.println("remaning balance is:" + balance);
		return balance;
	}
}
