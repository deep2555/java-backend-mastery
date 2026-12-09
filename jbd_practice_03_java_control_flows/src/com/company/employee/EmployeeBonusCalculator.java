package com.company.employee;

public class EmployeeBonusCalculator {

	public static void main(String[] args) {
		 
		double salary = 5000;
		int rating =5;
		double bonus = 0;
		
		// logic
		if(rating == 1 || rating == 2) {
			System.out.println("no bonus for employee");
		}
		else if(rating == 3) {
			System.out.println("bonus will be 10 percent");
			 bonus = (salary * 10)/100;
			 
		}
		else if (rating == 4) {
			System.out.println("bonus will be 15 percent");
			 bonus = (salary * 15)/100;
		}
		else if (rating == 5) {
			System.out.println("bonus will be 20 percent");
			 bonus = (salary * 20)/100;
		}
		else {
			System.err.println("invalid performance rating");
			return;
		}
		
		System.out.println("Bonus: " + bonus);
        System.out.println("Total salary: " + (salary + bonus));
        
        
        
        
       // we can use switch case statement in this as well
	}
}
