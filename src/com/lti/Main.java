package com.lti;

import java.util.Arrays;
import java.util.List;

// 456, 789,893,66 = 15 => 6 => 
//{786,456,234,980,456,141}

public class Main {
	
	private static int value =10;

	private static void demo()
	{
		System.out.println("hello");
	}

	public static void main(String[] args) {
		
		int i =10;
		byte b = 20;
		short s =30;
		long l=40L;
		float f =50.0f;
		double d=60.10;
		boolean flag =false;
		char c='h';
		
		System.out.println(i+" "+b+" "+s+" "+l+" "+f+" "+d+" "+flag+" "+c);
		
		Integer int1=new Integer(10);
		Integer int2=new Integer(20);
		Integer int3 =new Integer(int1.intValue()+int2.intValue());
		
		System.out.println(int3);
		
		System.out.println(value);
		demo();
		
	}

}