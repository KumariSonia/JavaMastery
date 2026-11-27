package LearningUdemy;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Person1 implements Serializable{
	private static final long serialVersionUID = 1L;
	String name ;

	public Person1(String name) {
		super();
		this.name = name;
	}
	
	
}

public class Demo {
	
	static void serialize(Person1 p) throws Exception{
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data.ser"));
		out.writeObject(p);
		out.close();
	}

	static Person1 deserialize() throws Exception{
		
		ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.ser"));
		Person1 p = (Person1) in.readObject();
		in.close();
		return p;
		
	}
	
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		Person1 p1 = new Person1("Sonia");
		
		serialize(p1);
		Person1 p2 = deserialize();
		
System.out.println(p2.name);
	}

}
