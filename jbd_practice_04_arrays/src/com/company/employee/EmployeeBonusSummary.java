package com.company.employee;

public class EmployeeBonusSummary {

	public static void main(String[] args) {
		
		calculateBonus("Alex", 500, 1000, 1500);
		calculateBonus("John", 200, 300);
		calculateBonus("David");
		
	}
	
	public static void calculateBonus(String empName, double... bonus) {
		double totalBous = 0;
		
		for(double bon : bonus) {
			totalBous +=bon;
		}
		System.out.println("employee : "+ empName + " has the total bonus: "+ totalBous);
		
	}
}

