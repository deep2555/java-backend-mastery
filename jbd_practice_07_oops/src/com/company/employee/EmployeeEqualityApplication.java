package com.company.employee;

import java.util.Objects;

public class EmployeeEqualityApplication {
	public static void main(String[] args) {
		EmployeeCheck emp1 = new EmployeeCheck(1001, "Alex", "Engineering");
		EmployeeCheck emp2 = new EmployeeCheck(1001, "Alex", "Finance");
		EmployeeCheck emp3 = new EmployeeCheck(1002, "John", "Engineering");

		EmployeeCheck emp4 = emp1;
		
		
		System.out.println(emp1 == emp2);
		System.out.println(emp1.equals(emp2));
		System.out.println(emp1.equals(emp3));
		System.out.println(emp1.equals(emp4));
		System.out.println(emp1.equals(null));
		System.out.println(emp1.equals("Alex"));
	}
}

class EmployeeCheck {

	private int id;
	private String name;
	private String department;	

	public EmployeeCheck(int id, String name, String department) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployeeCheck other = (EmployeeCheck) obj;
		return this.id == other.id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

}