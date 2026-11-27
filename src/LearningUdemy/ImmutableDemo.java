package LearningUdemy;

public class ImmutableDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Address a = new Address("Gurugram");
		Person p = new Person("Sonia", a);
		
		a.city="delhi";
		Address temp =p.getAddress();
		temp.city="mumbai";
		
		System.out.println(p.getAddress().city);

	}

}
