package com.lti.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//from the list of employees , campute total combined salary of all the employees. Operation should be very fast

public class Question19 {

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
		
	int sumSalary =	list.parallelStream().collect(Collectors.summingInt(Employee::getSalary));
	
	System.out.println(sumSalary);

	}

}
