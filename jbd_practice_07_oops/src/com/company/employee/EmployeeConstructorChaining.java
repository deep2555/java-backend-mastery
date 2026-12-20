package com.company.employee;

public class EmployeeConstructorChaining {

	int id;
	String name;
	String department;
	double salary;
	
	public EmployeeConstructorChaining() {
		this(0, "unknown", "unassign", 0);
		System.out.println("constructor 1");
	}
	
	
	public EmployeeConstructorChaining(int id, String name) {
		this(id, name, "unassign", 0);
		System.out.println("constructor 2");
		
	}



	public EmployeeConstructorChaining(int id, String name, String department, double salary) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
		System.out.println("constructor 3");
	}

	public void displayDetails() {
		System.out.println("EmployeeConstructorChaining [id=" + id + ", name=" + name + ", department=" + department
				+ ", salary=" + salary + "]");
	}

	
	public static void main(String[] args) {
		EmployeeConstructorChaining emp1 =
		        new EmployeeConstructorChaining();

		EmployeeConstructorChaining emp2 =
		        new EmployeeConstructorChaining(1001, "Alex");

		EmployeeConstructorChaining emp3 =
		        new EmployeeConstructorChaining(
		            1002, "John", "Engineering", 6000);

		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
	}
}


