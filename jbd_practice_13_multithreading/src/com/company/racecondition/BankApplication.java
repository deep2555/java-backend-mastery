package com.company.racecondition;

public class BankApplication {

	public static void main(String[] args) {
		BankAccount bankAccount = new BankAccount("AC-1001");
		DepositTask depositTask1 = new DepositTask(bankAccount, 1, 100000);
		DepositTask depositTask2 = new DepositTask(bankAccount, 1, 100000);

		Thread t1 = new Thread(depositTask1, "Deposit-worker-1");
		Thread t2 = new Thread(depositTask2, "Deposit-worker-2");

		t1.start();
		t2.start();

		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			// TODO Auto-generated catch block
			e.printStackTrace();
			return;
		}
		double expectedBalance = 201000;
		double difference = expectedBalance - bankAccount.getBalance();
		System.out.printf("""
		        Expected Balance : %.2f
		        Actual Balance   : %.2f
		        Difference       : %.2f
		        """,
		        expectedBalance,
		        bankAccount.getBalance(),
		        difference);

	}
}
