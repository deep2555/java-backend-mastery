package com.company.bank;

public class BankAccount {

	private int accountId;
	private String customerName;

	public BankAccount(int accountId, String customerName) {
		super();
		this.accountId = accountId;
		this.customerName = customerName;
	}

	public int getAccountId() {
		return accountId;
	}

	public String getCustomerName() {
		return customerName;
	}

	@Override
	public String toString() {
		return "BankAccount [accountId=" + accountId + ", customerName=" + customerName + "]";
	}

}
