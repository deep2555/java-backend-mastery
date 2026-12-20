package com.company.employee;

public class EmployeeEmailGenerator {

	public static void main(String[] args) {

		String name = "Alex";
		int employeeId = 1001;
		String department = "Engineering";
		
		System.out.println(generateEmail(name, employeeId, department));
	}

	public static String generateEmail(String name, int employeeId, String department) {

		return """
				Dear:%s
				Welcome to our company!
				Employee ID: %d
				Department: %s

				We are excited to have you on our team.

				Regards,
				HR Team
				""".formatted(name, employeeId,department);

	}
}
