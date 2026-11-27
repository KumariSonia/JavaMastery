package com.lti.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

//Find the second-highest distinct salary from a list.

public class SecondHighestSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	      List<Integer> salaries =
	                Arrays.asList(50000, 80000, 70000, 80000, 90000);
	      
	      Optional<Integer> secondHighest = salaries.stream().distinct()
	    		  .sorted(Comparator.reverseOrder()).skip(1).findFirst();
	      
	      if(secondHighest.isPresent()) {
	    	  System.out.println("secondhighest salary present and is "+secondHighest.get());
	      }
	      
	      else {
	    	  System.out.println("second highest salry not presnet");
	      }
	}

}
