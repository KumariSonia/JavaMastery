package LearningUdemy.streams;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

//calculate age from given dob

public class CalculateAge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//creating a scanner object to read the user input
		
		try(Scanner input = new Scanner(System.in)){
			
			System.out.println("please enter birth date in yyyy-mm-dd");
			
			String stringBirthDate=input.nextLine();
			
			LocalDate birthDate =LocalDate.parse(stringBirthDate);
			
			LocalDate currentDate = LocalDate.now();
			
			Period age = Period.between(birthDate, currentDate);
			
			System.out.println("you are "+age.getYears()+" years old");
			
		}

	}

}
