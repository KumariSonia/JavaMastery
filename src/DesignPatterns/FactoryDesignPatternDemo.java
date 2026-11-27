package DesignPatterns;

interface Notification {
	public void sendNotification(String message);
}

class MessageNotification implements Notification {

	@Override
	public void sendNotification(String message) {
		// TODO Auto-generated method stub
		System.out.println("Message notification : " + message);

	}

}

class EmailNotification implements Notification {

	@Override
	public void sendNotification(String message) {
		// TODO Auto-generated method stub
		System.out.println("Email Notification : " + message);

	}

}

class NotificationFactory {

	public static Notification createNotification(String type) {

		if (type.equalsIgnoreCase("EMAIL")) {

			return new EmailNotification();

		} else if (type.equalsIgnoreCase("SMS")) {
			return new MessageNotification();

		}
		return null;

	}
}

public class FactoryDesignPatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Notification emailNotification = NotificationFactory.createNotification("EMAIL");

		emailNotification.sendNotification("email sent welcome to java factory");

		Notification messageNotification = NotificationFactory.createNotification("SMS");

		messageNotification.sendNotification("OTP sent suceessfully");

	}

}
