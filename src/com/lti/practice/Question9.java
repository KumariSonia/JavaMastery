package com.lti.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//sort employee by salary then name

public class Question9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Employee> list = Arrays.asList(
				new Employee("Abhishek", "IT", 50000),
				new Employee("Ankit", "IT", 70000),
				new Employee("Rahul", "HR", 40000),
				new Employee("Tina", "HR", 45000),
				new Employee("Esha", "Finance", 60000),
				new Employee("Naman", "Finance", 50000),
				new Employee("Sachit", "IT", 80000),
				new Employee("Pushp", "Marketing", 50000),
				new Employee("Sumit", "Marketing", 52000),
				new Employee("Diksha", "HR", 45000),
				new Employee("Rohan", "Finance", 60000)
				);
		
	List<Employee> sortedList =list.stream().sorted(Comparator.comparingInt(Employee::getSalary).thenComparing(Employee::getName)).collect(Collectors.toList());
	
	sortedList.forEach(System.out::println);
	
	}

}
