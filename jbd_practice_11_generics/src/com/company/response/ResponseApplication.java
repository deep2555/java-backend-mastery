package com.company.response;

public class ResponseApplication {

	public static void main(String[] args) {
		ResponseUtility util = new ResponseUtility();
		
		ApiResponse<Integer> order =
		        util.success(1001);

		ApiResponse<Double> payment =
				util.success(1500.0);

		ApiResponse<String> notification =
				util.success("Order delivered");

		ApiResponse<Integer> failedOrder =
				util.failure("Order not found");
		
		System.out.println(order);
		System.out.println(payment);
		System.out.println(notification);
		System.out.println(failedOrder);
	}
}
