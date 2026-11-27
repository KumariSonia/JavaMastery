package DesignPatterns;

interface PaymentStrategy {
	void pay(int amount);
}

class CreditCardPayment implements PaymentStrategy {

	@Override
	public void pay(int amount) {
		// TODO Auto-generated method stub
		System.out.println("paid amount " + amount + " using creditCard");
	}

}

class UpiPayment implements PaymentStrategy {

	@Override
	public void pay(int amount) {
		// TODO Auto-generated method stub
		System.out.println("paid amount " + amount + " using UPI");
	}

}

class PayPalPayment implements PaymentStrategy {
	@Override
	public void pay(int amount) {
		// TODO Auto-generated method stub
		System.out.println("paid amount " + amount + " using Paypal");
	}
}

class ShoppingCart {
	PaymentStrategy strategy;

	public ShoppingCart(PaymentStrategy strategy) {
		super();
		this.strategy = strategy;
	}

	public void setStrategy(PaymentStrategy strategy) {
		this.strategy = strategy;
	}

	public void checkout(int amount) {
		strategy.pay(amount);
	}

}

public class StrategyPatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ShoppingCart c = new ShoppingCart(new CreditCardPayment());
		
		c.checkout(567);
		
		c.setStrategy(new UpiPayment());
		c.checkout(675);
		
		c.setStrategy(new PayPalPayment());
		c.checkout(786);

	}

}
