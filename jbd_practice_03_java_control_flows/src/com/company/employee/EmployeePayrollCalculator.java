package com.company.employee;

public class EmployeePayrollCalculator {

	public static void main(String[] args) {

		double[] salary = { 3000, 4500, 5000, 3500, 6000 };
		double totalSalary = 0;
		double averageSalary = 0;
		int count = 0;

		/*
		 * perform operation Calculate the total salary expense. Calculate the average
		 * employee salary. Count how many employees earn more than 4000.
		 */

		for (int i = 0; i < salary.length; i++) {
			totalSalary += salary[i];

			if (salary[i] > 4000) {
				count++;
			}
		}
		averageSalary = totalSalary / salary.length;
		System.out.println("Total payroll: " + totalSalary);
		System.out.println("Average salary: " + averageSalary);
		System.out.println("Employees earning above 4000: " + count);
	}
}
