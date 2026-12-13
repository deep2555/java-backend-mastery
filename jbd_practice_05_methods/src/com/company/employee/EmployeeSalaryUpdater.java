package com.company.employee;

public class EmployeeSalaryUpdater {

	public static void main(String[] args) {
		double[] salaries = {3000, 4000, 5000};
		for(double sal : salaries) {
			System.out.println("before increase "+ sal);
		}
		
		increaseSalary(salaries);
		
		for(double sal : salaries) {
			System.out.println("after increase "+ sal);
		}
	}

	public static void increaseSalary(double [] salaries) {
		// increase salaries by 10 percent
		for(int i= 0; i<salaries.length; i++) {
			salaries[i] += (salaries[i] *10 )/ 100;
			
		}
	}
}
