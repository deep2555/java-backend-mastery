package com.company.notification;

public class NotificationApplication {

	
	public static void main(String[] args) {
		

		NotificationTask task1 = new NotificationTask("Alex", "Payment Successful");
		NotificationTask task2 = new NotificationTask("John", "Money Recieved");
		NotificationTask task3 = new NotificationTask("David", "Statement Available");

		Thread th1 = new Thread(task1, "Worker-1");
		Thread th2 = new Thread(task2, "Worker-2");
		Thread th3 = new Thread(task3, "Worker-3");
		
		th1.start();
		th2.start();
		th3.start();
		
		System.out.println("main application completed");
	}
}
