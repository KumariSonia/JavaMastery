package LearningUdemy;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student>{
	private String name;
	private int marks;
	
	public Student(String name, int marks) {
		super();
		this.name = name;
		this.marks = marks;
	}

	public int getMarks() {
		return marks;
	}


	public String getName() {
		return name;
	}


	@Override
	public String toString() {
		return "Student [name=" + name + ", marks=" + marks + "]";
	}

	@Override
	public int compareTo(Student other) {
		// TODO Auto-generated method stub
		return Integer.compare(this.marks, other.marks);
	}

}

class NameComparator implements Comparator<Student>{

	@Override
	public int compare(Student s1, Student s2) {
		// TODO Auto-generated method stub
		return s1.getName().compareTo(s2.getName());
	}
	
}

class MarkDesComparator implements Comparator<Student>{

	@Override
	public int compare(Student s1, Student s2) {
		// TODO Auto-generated method stub
		return Integer.compare(s2.getMarks(), s1.getMarks());
	}
	
}
 
 public class CompratorComprableEx {
		
		
		public static void main(String[] args) throws Exception {
			// TODO Auto-generated method stub
		List<Student> list = Arrays.asList(new Student("Sonia",92),
				new Student("Pranay",98),
				new Student("Kareena",67));
		
		Collections.sort(list);//using comparable
		System.out.println("sorting by maks ascending order "+list);
		
		Collections.sort(list,new NameComparator());
		
		System.out.println("Sorting by name ascending order "+list);
		
		Collections.sort(list,new MarkDesComparator());
		System.out.println("Sorting by descending marks "+list);
		}

	}

 
 
