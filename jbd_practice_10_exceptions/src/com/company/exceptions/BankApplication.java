package com.company.exceptions;

public class BankApplication {

	public static void main(String[] args) {
		BankAccount account  = new BankAccount(5000);
		
		double[] amount = {1000,6000,-500,2000};
		
		for(double amt : amount) {
			
			try {
				account.withdraw(amt);
			
			} catch (Exception e) {
				// TODO Auto-generated catch block
				System.out.println(e.getMessage());
			}finally {
				account.getBalance();
			}
		}
	}
}
