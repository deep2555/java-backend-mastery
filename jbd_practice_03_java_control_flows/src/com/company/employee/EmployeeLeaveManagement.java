package com.company.employee;

public class EmployeeLeaveManagement {

	public static void main(String[] args) {

		String designation = "Developer";

		int annualLeave = switch (designation.toUpperCase()) {

		case "Developer" -> 25;
		case "Intern" -> 10;
		case "Manager" -> 30;

		default -> 0;
		};

		System.out.println("the employee got : " + annualLeave + " days");

	}
}
