package com.company.employee;

public class EmployeeBonusCalculator {

	public static void main(String[] args) {
		
//		CompanyEmployee[] employees = {
//			    new CompanyDeveloper(1001, "Alex", 5000),
//			    new CompanyManager(1002, "John", 8000),
//			    new CompanyTester(1003, "David", 4000)
//			};
//
//			for (CompanyEmployee employee : employees) {
//			    employee.displayDetails();
//			}
		CompanyEmployee employee =
		        new CompanyManager(1004, "Sarah", 10000);

		System.out.println(employee.calculateBonus());

		employee = new CompanyDeveloper(1005, "Mike", 10000);

		System.out.println(employee.calculateBonus());
	}
}

class CompanyEmployee {

	protected int id;
	protected String name;
	protected double salary;

	public CompanyEmployee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public double calculateBonus() {
		return 0.00;

	}

	public void displayDetails() {
		System.out.println("CompanyEmployee [id=" + id + ", name=" + name + ", salary=" + salary + ", Bonus="
				+ calculateBonus() + "]");
	}

}

class CompanyDeveloper extends CompanyEmployee {

	public CompanyDeveloper(int id, String name, double salary) {
		super(id, name, salary);

	}

	@Override
	public double calculateBonus() {
		return (salary * 10) / 100;
	}

}

class CompanyManager extends CompanyEmployee {

	public CompanyManager(int id, String name, double salary) {
		super(id, name, salary);

	}

	@Override
	public double calculateBonus() {

		return (salary * 20) / 100;
	}

}

class CompanyTester extends CompanyEmployee {

	public CompanyTester(int id, String name, double salary) {
		super(id, name, salary);

	}

	@Override
	public double calculateBonus() {

		return (salary * 5) / 100;
	}

}