package LearningUdemy;

public final class Person {

	private final String name;
	private final Address address;

	public Person(String name, Address address) {
		super();
		this.name = name;
		this.address = new Address(address.city);
	}

	public String getName() {
		return name;
	}

	public Address getAddress() {
		return new Address(address.city);
	}

}
