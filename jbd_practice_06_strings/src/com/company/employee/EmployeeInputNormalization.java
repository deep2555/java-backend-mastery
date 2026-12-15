package com.company.employee;

import java.util.Locale;

public class EmployeeInputNormalization {

	public static void main(String[] args) {

		String name = "  Alex Smith  ";
		String email = "  ALEX@COMPANY.COM  ";
		String department = "  engineering  ";

		normalizeName(name);
		System.out.println(normalizeEmail(email));
		System.out.println(normalizeDepartment(department));
	}

	// different methods
	public static String normalizeName(String name) {
		String trim = name.trim();
		System.out.println(trim);
		return trim;
	}

	public static String normalizeEmail(String email) {
		return email.trim().toLowerCase(Locale.ROOT);

	}

	public static String normalizeDepartment(String department) {
		return department.trim().toUpperCase(Locale.ROOT);
		// Your logic
	}
}
