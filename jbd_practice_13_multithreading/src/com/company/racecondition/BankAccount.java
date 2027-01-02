package com.company.racecondition;

public class BankAccount {

	private String accountNumber;
	// private double balance;   normal case 
	// with volatile 
	private volatile double  balance;
	
	public BankAccount(String accountNumber) {
		super();
		this.accountNumber = accountNumber;
	}
	
	// methods for normal testing race condition
	public void deposit(double amount){
		balance += amount;
	}
	
	public double getBalance(){
		return balance;
	}
	
}
