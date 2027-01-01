package com.company.notification;

public class NotificationTask implements Runnable{

	private String customerName;
	private String message;
	
	
	
	public NotificationTask(String customerName, String message) {
		super();
		this.customerName = customerName;
		this.message = message;
	}



	@Override
	public void run() {
		for(int i =1; i<=3; i++) {
			System.out.printf("%s | %s | %s | %d%n",
			        Thread.currentThread().getName(),
			        customerName,
			        message,
			        i);
		}
		
	}
	
	
}
