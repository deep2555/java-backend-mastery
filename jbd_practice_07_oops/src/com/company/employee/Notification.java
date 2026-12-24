package com.company.employee;

interface Notification {

	void sendNotification(String message);

	default void deliveryConfirmation() {
		System.out.println("message delivered successfully");
	}
}

class EmailNotification implements Notification {

	@Override
	public void sendNotification(String message) {
		System.out.println("sending email:" + message);

	}

}

class SMSNotification implements Notification {

	@Override
	public void sendNotification(String message) {
		System.out.println("sending sms: " + message);

	}

	@Override
	public void deliveryConfirmation() {
		System.out.println("sms delivered comfirm ");
	}

}

class PushNotification implements Notification {

	@Override
	public void sendNotification(String message) {
		System.out.println("sending push notification: " + message);

	}

}

class NotificationService {

	void notifyUser(Notification notification, String message) {
		notification.sendNotification(message);
		notification.deliveryConfirmation();
	}
}
