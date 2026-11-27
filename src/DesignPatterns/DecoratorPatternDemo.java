package DesignPatterns;

interface Coffee {
	String getDescription();

	double getCost();
}

class SimpleCoffee implements Coffee {

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return "Simple Coffee";
	}

	@Override
	public double getCost() {
		// TODO Auto-generated method stub
		return 32.56;
	}

}

class CoffeeDecoprator implements Coffee {
	protected Coffee coffee;

	public CoffeeDecoprator(Coffee coffee) {
		super();
		this.coffee = coffee;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return coffee.getDescription();
	}

	@Override
	public double getCost() {
		// TODO Auto-generated method stub
		return coffee.getCost();
	}

}

class MilkCoffeeDecorator implements Coffee {

	protected Coffee coffee;

	public MilkCoffeeDecorator(Coffee coffee) {
		super();
		this.coffee = coffee;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return coffee.getDescription() + "with milk";
	}

	@Override
	public double getCost() {
		// TODO Auto-generated method stub
		return coffee.getCost() + 10.0;
	}

}

class SugarCoffeeDecorator implements Coffee {

	protected MilkCoffeeDecorator coffee;

	public SugarCoffeeDecorator(MilkCoffeeDecorator coffee) {
		super();
		this.coffee = coffee;
	}

	@Override
	public String getDescription() {
		// TODO Auto-generated method stub
		return coffee.getDescription() + "With Sugar";
	}

	@Override
	public double getCost() {
		// TODO Auto-generated method stub
		return coffee.getCost() + 5.0;
	}

}

public class DecoratorPatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Coffee c1 = new SimpleCoffee();

		System.out.println(c1.getDescription() + " Cost : " + c1.getCost());

		Coffee c2 = new MilkCoffeeDecorator(new SimpleCoffee());

		System.out.println(c2.getDescription() + " Cost : " + c2.getCost());

		Coffee c3 = new SugarCoffeeDecorator(new MilkCoffeeDecorator(new SimpleCoffee()));

		System.out.println(c3.getDescription() + " Cost : " + c3.getCost());

	}

}
