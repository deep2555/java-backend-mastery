package com.company.employee;

public class EmployeeRoleValidator {

	public static void main(String[] args) {
		String[] roles = { "ADMIN", new String("ADMIN"), "  admin  ", "MANAGER", "EMPLOYEE", "admin", "  ADMIN  ",
				null,"Customer" };

		for (String role : roles) {
//			System.out.println(role);
			System.out.println(validateRole(role));
		}
	}

	public static String validateRole(String roles) {

		// validate
		if (roles == null) {
			return " access denied";
		}
		roles = roles.strip();

		if ("ADMIN".equalsIgnoreCase(roles)) {
			return "full access";
		}
		if ("MANAGER".equalsIgnoreCase(roles)) {
			return  "Limited access";
		}
		if ("EMPLOYEE".equalsIgnoreCase(roles)) {
			return "read- only access";
		}
		

		return "access denied";

	}

}
