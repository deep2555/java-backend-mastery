package com.company.payment;

public class PaymentApplication {

	public static void main(String[] args) {
		PayementResult r1 = new PaymentSuccess("TXN1001", 5000);

		PayementResult r2 = new PaymentFailure(101, "Insufficient balance");

		PayementResult r3 = new PaymentPending("TXN1002", 15);
		
		PaymentResultService service = new PaymentResultService();
		System.out.println(service.generateResponse(r1));
		System.out.println(service.generateResponse(r2));
		System.out.println(service.generateResponse(r3));
	}
}
