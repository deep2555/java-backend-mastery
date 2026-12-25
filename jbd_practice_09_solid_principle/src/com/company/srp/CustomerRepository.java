package com.company.srp;

import java.util.HashMap;
import java.util.Map;

public class CustomerRepository {

	Map<String, String> customerStore = new HashMap<>();

	Map<String, String> saveCustomer(String name, String email) {
		System.out.println("saving the customer ");
		customerStore.put(name, email);
		return customerStore;
	}

}
