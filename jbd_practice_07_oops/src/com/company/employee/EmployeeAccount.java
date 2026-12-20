package com.company.employee;

public class EmployeeAccount {

	private int id;
	private String name;
	private double salary;
	private String department;

	public EmployeeAccount(int id, String name, double salary, String department) {
		if (id >0) {
			this.id = id;
		}

		setName(name);;
		setSalary(salary);;
		setDepartment(department);
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name == null || name.isBlank()) {
			System.out.println("name is mandatory");
		}else {
			this.name = name;
		}
		
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		if (salary >= 0) {
			this.salary = salary;
		}

	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		if (department == null ||  department.isBlank() ) {
			System.out.println("department is mandatory");
		}else {
			this.department = department;
		}
		
	}

	@Override
	public String toString() {
		return "EmployeeAccount [id=" + id + ", name=" + name + ", salary=" + salary + ", department=" + department
				+ "]";
	}

	public static void main(String[] args) {
		EmployeeAccount emp = new EmployeeAccount(1001, "Alex", 5000, "Engineering");

		emp.setSalary(6000);
		emp.setSalary(-2000);
		emp.setName("");
		emp.setDepartment(null);

		System.out.println(emp.getId());
		System.out.println(emp.getName());
		System.out.println(emp.getSalary());
		System.out.println(emp.getDepartment());
	}

}
