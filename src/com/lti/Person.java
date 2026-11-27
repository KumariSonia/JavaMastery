package com.lti;

import java.util.HashSet;
import java.util.Objects;

public class Person {
	
	String name ;
	int age;
	

	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	
	

//	@Override
//	public int hashCode() {
//		return Objects.hash(age, name);
//	}




//	@Override
//	public boolean equals(Object obj) {
//		if (this == obj)
//			return true;
//		if (obj == null)
//			return false;
//		if (getClass() != obj.getClass())
//			return false;
//		Person other = (Person) obj;
//		return age == other.age && Objects.equals(name, other.name);
//	}




	public static void main(String[] args) {
		
		String original = "helo";
		String copy = original;
		
		System.out.println("original "+original);
		System.out.println("copy "+copy);
		
		original = original.concat("world");
		
		System.out.println("after original "+original);
		System.out.println("after copy "+copy);
		
		
	}

}
