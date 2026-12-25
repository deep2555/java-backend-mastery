package com.company.srp;

public class CustomerValidator {

	boolean validate(String name, String email) {

		if (name.isBlank()|| name == null) {
			throw new IllegalArgumentException("name cannot be blank or null");
		}

		if (email.isEmpty() || name == null || !email.contains("@")) {
			throw new IllegalArgumentException("email cannot be blank or null and atleast contain @");
		}

		return true;

	}
}

