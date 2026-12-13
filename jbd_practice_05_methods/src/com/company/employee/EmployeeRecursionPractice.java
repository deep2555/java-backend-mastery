package com.company.employee;

public class EmployeeRecursionPractice {

	public static void main(String[] args) {

		double[] salaries = {3000, 4000, 5000, 6000};
		System.out.println(calculateSalary(salaries, 0));
	}

	public static double calculateSalary(double[] salary, int index) {
		
		System.out.println("the lenght is  + "+ salary.length);
		// base condition
		if(index == salary.length) {
			return 0;
		}
		
		return salary[index] + calculateSalary(salary, index+1);
		
		
				
		
	}
		
}
