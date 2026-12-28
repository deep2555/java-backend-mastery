package com.company.bank;

import java.util.ArrayList;
import java.util.List;

public class BankApplication {

	public static void main(String[] args) {

		List<SavingAccount> source = new ArrayList<>();

		source.add(new SavingAccount(1001, "Alex", 5000));
		source.add(new SavingAccount(1002, "John", 8000));
		source.add(new SavingAccount(1003, "David", 3000));

		List<BankAccount> destination = new ArrayList<>();

		AccountBackupService.backupAccount(source, destination); // return destination output

		for (BankAccount account : destination) {
			System.out.println(account);
		}

		System.out.println("Total source accounts: " + source.size());

		System.out.println("Total backup accounts: " + destination.size());
	}
}
