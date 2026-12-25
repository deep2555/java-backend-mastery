package com.company.banking;

public class TransactionApplication {
	public static void main(String[] args) {
		Transaction t1 = new Deposit();
		Transaction t2 = new Withdrawal();
		Transaction t3 = new Transfer();
		Transaction t4 = new InternationalTransfer();

		t1.processTransaction(5000);
		t2.processTransaction(2000);
		t3.processTransaction(1500);
		t4.processTransaction(3000);
	}
}
