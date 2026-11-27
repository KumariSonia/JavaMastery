package LearningUdemy;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOError;
import java.io.IOException;
import java.util.function.Consumer;

class ApplicationEception extends Exception{
	
	public ApplicationEception(String message, Throwable cause) {
		super(message,cause);
	}
}


class FileService{
	public void readFile() throws ApplicationEception{
		try {
			
			FileReader reader = new FileReader("config.txt");
			
		} catch (FileNotFoundException e) {
			
			// TODO: handle exception
			throw new ApplicationEception("Unable to load configuration file", e);
		}
	}
}


class InvalidAgeException extends RuntimeException{
	public InvalidAgeException(String message) {
		// TODO Auto-generated constructor stub
		super(message);
	}
}
public class ExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//	
//		FileService file = new FileService();
//		try {
//			file.readFile();
//			
//		} catch (ApplicationEception e) {
//			// TODO: handle exception
//			e.printStackTrace();
//		}
//int age =17;
//		
//		try {
//			checkAge(age);
//			
//		} catch (InvalidAgeException e) {
//			// TODO: handle exception
//			System.out.println(e);
//		}

		
		Consumer<Integer> consumer = n->{
			int result = n/0;
			System.out.println(result);
			
		};
		
		try {
			consumer.accept(10);
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exception thrown inside lamda "+e.getClass().getSimpleName());
		}
		
		Runnable r = ()->{
			
			try {
				throw new IOException("file error");
				
			} catch (IOException e2) {
				// TODO: handle exception
				System.out.println("handled inside lamda "+e2.getMessage());
			}
			
		};
		
		r.run();
		
	}

	private static void checkAge(int age) {
		// TODO Auto-generated method stub
		if(age<18 )
		{
			throw new InvalidAgeException("age must be greater than 18");
		}
		
	}

}
