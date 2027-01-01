	package com.company.banking;

public class BankApplication{

	public static void main(String[] args) {
		BankStatementThread bankStatementThread =new BankStatementThread();
		TransactionThread transactionThread = new TransactionThread();
		
		bankStatementThread.setName("Statement-worker");
		transactionThread.setName("Transaction-worker");
		
		bankStatementThread.start();
		transactionThread.start();
		
		
	}
}
