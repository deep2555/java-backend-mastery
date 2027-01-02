package com.company.monitorslock;

public class BankAccount {

	private String accountNumber;
	private int balance;
	private static int totalTransaction;
	
	

	public BankAccount(String accountNumber, int balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	// methods
	public synchronized void deposit(int amount) {
		// Increase account balance and call incrementTransactions().
		balance += amount;
		incrementTransactions();
	}

	public synchronized int getBalance() {
		return balance;
	}

	public static synchronized void incrementTransactions() {
		// Increase global transaction counter by 1
		totalTransaction++;

	}
	
	public static synchronized int getTotalTransactions() {
		return totalTransaction;
	}
}
