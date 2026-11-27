package com.lti.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

//find the highest paid employee in each department

public class Question14 {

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
		
		Map<String, Optional<Employee>> map = 
				list.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.maxBy(Comparator.comparingInt(Employee::getSalary))));
	
		map.forEach((dept,emp)-> System.out.println(dept+" "+emp.orElse(null)));
		
	
	}

}
