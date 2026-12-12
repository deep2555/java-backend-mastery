package com.company.employee;

public class EmployeeSalaryAnalysis {

	public static void main(String[] args) {

		double[] salary = { 4500, 3200, 7800, 2900, 5600 };

		double highestSalary = salary[0];
		double lowestSalary = salary[0];
		int highestIndex = 0;

		for (int i = 1; i < salary.length; i++) {
			
			//compare and set the value
			if(salary[i] > highestSalary) {
				highestSalary = salary[i];
				highestIndex = i;
			}
			if(salary[i] < lowestSalary) {
				lowestSalary = salary[i];
			}
			
		}
		
		System.out.println("highest salary is : "+ highestSalary);
		System.out.println("lowest salary is: "+ lowestSalary);
		System.out.println("highest index is: "+ highestIndex);
		

	}
}
