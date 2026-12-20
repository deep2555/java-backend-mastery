package com.company.employee;

public class EmployeeInheritance {

	public static void main(String[] args) {
		Developer dev = new Developer(1001, "Alex", 5000, "Java");

		Manager mgr = new Manager(1002, "John", 8000, 10);

		dev.displayDetail();
		System.out.println(dev.developSoftware());

		mgr.displayDetail();
		System.out.println(mgr.manageTeam());
	}

}

class Employee {
	// common fields
	int id;
	String name;
	double salary;

	public Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public void displayDetail() {
		System.out.println("EmployeeInheritance [id=" + id + ", name=" + name + ", salary=" + salary + "]");
	}
}

class Developer extends Employee {
	String programmingLanguage;

	public Developer(int id, String name, double salary, String programmingLanguage) {
		super(id, name, salary);
		this.programmingLanguage = programmingLanguage;
	}

	public String developSoftware() {

		return """
				the developer%S
				working on software,
				by using the programming language %S
				""".formatted(name, programmingLanguage);
	}

}

class Manager extends Employee {

	int teamSize;

	public Manager(int id, String name, double salary, int teamSize) {
		super(id, name, salary);
		this.teamSize = teamSize;
	}

	public String manageTeam() {

		return """
				the Manager%S
				manage the team,
				with the team size %d
				""".formatted(name, teamSize);
	}

}
