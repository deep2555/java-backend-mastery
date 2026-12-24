package com.company.employee;

public class NotificationApplication {

	public static void main(String[] args) {
		NotificationService service = new NotificationService();

		service.notifyUser(new EmailNotification(), "Order confirmed");

		service.notifyUser(new SMSNotification(), "Your OTP is 1234");

		service.notifyUser(new PushNotification(), "Order shipped");

	}

}
