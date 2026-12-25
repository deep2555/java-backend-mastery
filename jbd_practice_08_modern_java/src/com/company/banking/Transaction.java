package com.company.banking;

public abstract sealed class Transaction permits Deposit, Withdrawal, Transfer {

	public abstract void processTransaction(double amount);
}

final class Deposit extends Transaction {

	@Override
	public void processTransaction(double amount) {
		System.out.println("the deposit transaction process with amount: " + amount);

	}

}

final class Withdrawal extends Transaction {

	@Override
	public void processTransaction(double amount) {
		System.out.println("the withdrawal transaction proceed with : " + amount);

	}

}

non-sealed class Transfer extends Transaction {

	@Override
	public void processTransaction(double amount) {
		System.out.println("the transfer transaction proceed with : " + amount);

	}

}

class InternationalTransfer extends Transfer {

	@Override
	public void processTransaction(double amount) {
		System.out.println("the international transfer transaction proceed with : " + amount);

	}

}
