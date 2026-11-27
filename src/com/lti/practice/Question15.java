package com.lti.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//From the list of employees ,Convert the list into a comma-separated string of Employee names
//{Abhsihsek,Ankit,..}

public class Question15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> list = Arrays.asList(
				new Employee("Abhishek", "IT", 50000),
				new Employee("Ankit", "IT", 70000),
				new Employee("Rahul", "HR", 40000),
				new Employee("Tina", "HR", 45000),
				new Employee("Esha", "Finance", 60000),
				new Employee("Naman", "Finance", 55000),
				new Employee("Sachit", "IT", 80000),
				new Employee("Pushp", "Marketing", 50000),
				new Employee("Sumit", "Marketing", 52000));
		
		String listNames = list.stream().map(Employee::getName).collect(Collectors.joining(", "));
		
		System.out.println(listNames);
		
		

	}

}
