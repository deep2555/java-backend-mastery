package com.company.monitorslock;

public class BankApplication {

	public static void main(String[] args) {
		
		BankAccount bankAccount1 = new BankAccount("AC-1001", 1000);
		BankAccount bankAccount2 = new BankAccount("AC-1002", 1000);
		
		DepositTask task1 = new DepositTask(bankAccount1, 100000);
		DepositTask task2 = new DepositTask(bankAccount1, 100000);
		
		DepositTask task3 = new DepositTask(bankAccount2, 100000);
		DepositTask task4 = new DepositTask(bankAccount2, 100000);
		
		
		Thread t1 = new Thread(task1, "thread-Worker1");
		Thread t2 = new Thread(task2, "thread-Worker2");
		
		Thread t3 = new Thread(task3, "thread-Worker3");
		Thread t4 = new Thread(task4, "thread-Worker4");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
		try {
			t1.join();
			t2.join();
			t3.join();
			t4.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
			return;
		}
		
		System.out.println(bankAccount1.getBalance());
		System.out.println(bankAccount2.getBalance());
		
		System.out.println(BankAccount.getTotalTransactions());
	}
}
