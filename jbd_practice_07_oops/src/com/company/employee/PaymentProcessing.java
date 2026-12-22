package com.company.employee;

public class PaymentProcessing {

	public static void main(String[] args) {
		PaymentExecuteService service = new PaymentExecuteService();
		service.executePayments(new CreditCardPayment(), 1500);
		service.executePayments(new PayPalPayment(), 2500);
		service.executePayments(new BankTransferPayment(), 5000);
	}

}

class Payments {

	public void exectePayment(double amount) {
		System.out.println("processing the defaul payment: "+ amount);
	}
}

class CreditCardPayment extends Payments {

	@Override
	public void exectePayment(double amount) {
		System.out.println("processing the credit card payment: " + amount);
	}

}

class PayPalPayment extends Payments {

	@Override
	public void exectePayment(double amount) {
		System.out.println("processing the pay pal payment: " + amount);
	}

}

class BankTransferPayment extends Payments {

	@Override
	public void exectePayment(double amount) {
		System.out.println("processing the bank transfer payment: " + amount);
	}

}

class PaymentExecuteService {

	void executePayments(Payments payments, double amount) {
		payments.exectePayment(amount);
	}
}
