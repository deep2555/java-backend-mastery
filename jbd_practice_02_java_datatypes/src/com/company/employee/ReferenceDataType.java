package com.company.employee;

public class ReferenceDataType {

	public static void main(String[] args) {
		
		int[] employeesId = {1001,1002,1003};
		int [] newEmployeesId = employeesId;
		
		newEmployeesId[0] = 999;
		
		System.out.println(employeesId[0]);
		System.out.println(newEmployeesId[0]);
	}
}
