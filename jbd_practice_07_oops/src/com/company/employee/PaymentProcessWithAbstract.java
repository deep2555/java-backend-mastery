package com.company.employee;

public class PaymentProcessWithAbstract {

	public static void main(String[] args) {

		PaymentExecuteServices service = new PaymentExecuteServices();

		service.executePayments(new CreditCardPayments(), 1500);
		service.executePayments(new PayPalPayments(), 2500);
		service.executePayments(new BankTransferPayments(), 5000);
	}

}

abstract class Payment {

	abstract void exectePayments(double amount); // abstract method

	void generateReceipt(double amount) {
		System.out.println("payment done with amount : " + amount);
	}
}

class CreditCardPayments extends Payment {

	@Override
	public void exectePayments(double amount) {
		System.out.println("processing the credit card payment: " + amount);
	}

}

class PayPalPayments extends Payment {

	@Override
	public void exectePayments(double amount) {
		System.out.println("processing the pay pal payment: " + amount);
	}

}

class BankTransferPayments extends Payment {

	@Override
	public void exectePayments(double amount) {
		System.out.println("processing the bank transfer payment: " + amount);
	}

}

class PaymentExecuteServices {

	void executePayments(Payment payment, double amount) {
		payment.exectePayments(amount);
		payment.generateReceipt(amount);
	}
}
