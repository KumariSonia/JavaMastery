package com.lti.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//given the list of employees count how many employees in each department

public class Question11 {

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
				new Employee("Sumit", "Marketing", 52000));
		
		Map<String,Long> empCountByDep =  list.stream().collect(Collectors.groupingBy(e->e.getDept(),Collectors.counting()));
		
//		Map<String,Long> empCountByDep = list.stream().collect(Collectors.groupingBy(emp->emp.getDept(),Collectors.counting()));
		
		System.out.println(empCountByDep);
		
	}

}
