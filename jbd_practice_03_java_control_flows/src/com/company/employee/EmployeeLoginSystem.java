package com.company.employee;

import java.util.Scanner;

public class EmployeeLoginSystem {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int attempt = 1;
		int maxAttempt = 3;

		while (attempt <= maxAttempt) {
			System.out.println("enter the four digit code: ");
			int numberEnter = sc.nextInt();

			if (numberEnter == 1234) {
				System.out.println("login successfull");
				break;

			} else {
				attempt++;
				System.out.println("wrong password ");
				if (attempt > maxAttempt) {
					System.out.println("system or account locked ");
					break;
				}
			}
		}
		sc.close();

	}
}
