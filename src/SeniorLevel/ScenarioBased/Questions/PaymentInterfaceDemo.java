package SeniorLevel.ScenarioBased.Questions;

interface PaymentMethod {

	void pay(double amount);

	void refund(double amount);
}

class CardPayment implements PaymentMethod {

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub

		System.out.println("Card payment prcessed for the amopunt: " + amount);

	}

	@Override
	public void refund(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Card refund prcessed for the amopunt: " + amount);

	}

}

class UpiPayment implements PaymentMethod {

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Upi payment prcessed for the amopunt: " + amount);

	}

	@Override
	public void refund(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Upi refund prcessed for the amopunt: " + amount);

	}

}

public class PaymentInterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PaymentMethod payment = new CardPayment();
		payment.pay(201.32);

		payment = new UpiPayment();

		payment.pay(231.90);
		payment.refund(200.0);

	}

}
