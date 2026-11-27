package DesignPatterns;

interface ProtoType {
	ProtoType clone();
}

class Circle implements ProtoType {

	int radius;
	String color;

	public Circle(int radius, String color) {
		super();
		this.radius = radius;
		this.color = color;
	}

	@Override
	public ProtoType clone() {
		return new Circle(this.radius, this.color);
	}

	public void show() {
		System.out.println("Circle: radius=" + radius + " ,color =" + color);
	}
}

class Rectangle implements ProtoType {
	int length;
	int width;

	public Rectangle(int length, int width) {
		super();
		this.length = length;
		this.width = width;
	}

	@Override
	public ProtoType clone() {
		return new Rectangle(this.length, this.width);
	}

	public void show() {
		System.out.println("Rectangle: length=" + length + " ,width =" + width);
	}

}

public class ProtoTypePatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Circle c1 = new Circle(4, "yellow");
		Circle c2 = (Circle) c1.clone();

		c1.show();
		c2.show();

		Rectangle r1 = new Rectangle(56, 44);
		Rectangle r2 = (Rectangle) r1.clone();

		r1.show();
		r2.show();

	}

}
