package com.company.employee;

public class EmployeeQuaterlyPayroll {

	public static void main(String[] args) {

		double[][] salaries = { { 3000, 3500, 4000 }, { 4500, 4500, 5000 }, { 6000, 6500, 7000 } };

		double totalSalaryEmployee = 0;

		int length = salaries.length;
		

		System.out.println("length is :" + length);
		// find the total salary of each employee
		// find the total payroll

		for (int i = 0; i < length; i++) {

			double salaryPerEmployee = 0;

			for (int j = 0; j < salaries[i].length; j++) {
				System.out.println(salaries[i].length);
				salaryPerEmployee += salaries[i][j];
				
			}
			totalSalaryEmployee += salaryPerEmployee;
			System.out.println("employee " + (i + 1) + " : " + salaryPerEmployee);
		}
		System.out.println("employees total salary : " + totalSalaryEmployee);
	}
}
