package DesignPatterns;

import java.util.HashMap;
import java.util.Map;

interface Shape {
	void draw(int x, int y);
}

class Circles implements Shape {
	private String color;

	public Circles(String color) {
		super();
		this.color = color;
		System.out.println("Creating circle of color: " + color);
	}

	@Override
	public void draw(int x, int y) {
		// TODO Auto-generated method stub
		System.out.println("Drawing " + color + " Circle at (" + x + " , " + y + ")");
	}

}

class ShapeFactory {
	private static Map<String, Shape> circleMap = new HashMap<>();

	public static Shape getCircle(String color) {
		Shape c = circleMap.get(color);

		if (c == null) {
			c = new Circles(color);
			circleMap.put(color, c);
		}
		return c;
	}
}

public class FlyweightPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Shape c1 = ShapeFactory.getCircle("Red");
		c1.draw(10, 20);

		Shape c2 = ShapeFactory.getCircle("Green");
		c2.draw(12, 21);

		Shape c3 = ShapeFactory.getCircle("Red");
		c1.draw(11, 2);

		Shape c4 = ShapeFactory.getCircle("Pink");
		c1.draw(6, 6);

	}

}
