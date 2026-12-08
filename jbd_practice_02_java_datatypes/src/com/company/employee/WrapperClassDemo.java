package com.company.employee;

import java.util.ArrayList;

public class WrapperClassDemo {

	public static void main(String[] args) {
		ArrayList<Integer> employeeId = new ArrayList<>();
		
		employeeId.add(1001);
		employeeId.add(1002);
		
		int id = employeeId.get(0);
		
		System.out.println("id after unboxing is :"+ id);
		
		// handle the null value if any when performing the un-boxing
	}
}
