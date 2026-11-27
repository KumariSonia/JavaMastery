package com.lti.practice;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamPractice {

	public static void main(String[] args) {
		
		
		List<Employe> employees = Arrays.asList(
		        new Employe(1, "Amit", "IT", 80000),
		        new Employe(2, "Rahul", "HR", 60000),
		        new Employe(3, "Anjali", "IT", 95000),
		        new Employe(4, "Priya", "Finance", 75000),
		        new Employe(5, "Vikas", "IT", 90000),
		        new Employe(6, "Neha", "HR", 65000)
		);
		
//		Get a list of names of all employees, sorted alphabetically.
		
	List<String> names = employees.stream().map(Employe::getName).sorted().collect(Collectors.toList());
	
	names.stream().forEach(System.out::println);
	
	}

}

class Employe{

    private int id;
    private String name;
    private String department;
    private double salary;

    public Employe(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    
    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}