package com.company.employee;

public record EmployeeDTO(int id, String name, String department, double salary) {

	// compact constructor
	public EmployeeDTO {

		if (id <= 0) {
			throw new IllegalArgumentException("invalid employee id");
		}
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Invalid name");
		}
		if (department == null || department.isBlank()) {
			throw new IllegalArgumentException("Invalid department");
		}
		if(salary <=0) {
			throw new IllegalArgumentException("salary must be greater than 0");
		}
	}

}

