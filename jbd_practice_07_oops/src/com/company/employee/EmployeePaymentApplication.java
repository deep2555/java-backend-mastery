package com.company.employee;

public class EmployeePaymentApplication {

	public static void main(String[] args) {
		BankAccount account = new BankAccount("ACC1001", "Deutsche Bank", 1000);

		Employees emp = new Employees(1001, "Alex", 5000, account);

		emp.paySalary();
		emp.displayDetails();
	}
}

class BankAccount {

	private String accountNumber;
	private String bankName;
	private double balance;

	public BankAccount(String accountNumber, String bankName, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.bankName = bankName;
		this.balance = balance;
	}

	public void depositAmount(double amount) {
		if (amount > 0) {
			balance += amount;
		}
	}

	public String displayDetails() {
		return("BankAccount [accountNumber=" + accountNumber + ", bankName=" + bankName + ", balance="
				+ balance + "]");
	}

}

class Employees {

	private int id;
	private String name;
	private double salary;
	private BankAccount bankAccount;

	public Employees(int id, String name, double salary, BankAccount bankAccount) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.bankAccount = bankAccount;
	}

	public void paySalary() {
		bankAccount.depositAmount(salary);
	}

	public void displayDetails() {
		System.out.println(
				"Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", bankAccount=" + bankAccount.displayDetails() + "]");
	}

}