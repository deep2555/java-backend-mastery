package com.company.srp;

public class CustomerApplication {

	public static void main(String[] args) {
		CustomerService custService = new CustomerService();
		custService.registerCustomer("Alex", "alex@gmail.com");

		custService.registerCustomer("", "john@gmail.com");

		custService.registerCustomer("David", "davidgmail.com");
	}
	
}
