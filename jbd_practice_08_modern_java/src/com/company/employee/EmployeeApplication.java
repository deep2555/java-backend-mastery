package com.company.employee;

public class EmployeeApplication {

	public static void main(String[] args) {
		
		EmployeeDTO emp1 = new EmployeeDTO(1001, "Alex", "IT", 5000);
		EmployeeDTO emp2 = new EmployeeDTO(1001, "Alex", "IT", 5000);
		EmployeeDTO emp3 = new EmployeeDTO(1001, "Alex", "IT", 6000);
		
		System.out.println(emp1);
		System.out.println(emp1.name());
		System.out.println(emp1.salary());
		System.out.println(emp1 == emp2);
		System.out.println(emp1.equals(emp2));
		System.out.println(emp1.equals(emp3));
		System.out.println(emp1.hashCode() == emp2.hashCode());
		
		EmployeeDTO emp4 = new EmployeeDTO(-1, "John", "IT", 4000);
		System.out.println(emp4);
	}
}
