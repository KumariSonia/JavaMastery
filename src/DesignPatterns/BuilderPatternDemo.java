package DesignPatterns;

import DesignPatterns.User.Builder;

class User {
	private final int id;
	private  final String name;
	private final String email;
	private  final String address;
	private final String phone;

	private User(Builder builder) {
		super();
		this.id=builder.id;
		this.name = builder.name;
		this.email = builder.email;
		this.address = builder.address;
		this.phone = builder.phone;
	}

	public static class Builder {
		//Required paramater
		private final int id;
		private  final String name;
		
		//Optional field
		
		
		private  String email;
		private   String address;
		private  String phone;
		
		public Builder(int id ,String name) {
			this.id=id;
			this.name=name;
		}


		public Builder setEmail(String email) {
			this.email = email;
			return this;
		}

		public Builder setAddress(String address) {
			this.address = address;
			return this;
		}

		public Builder setPhone(String phone) {
			this.phone = phone;
			return this;
		}

		public User build() {
			return new User(this);
		}

	}

	public void show() {
		System.out.println("User Details : ");
		System.out.println(name + ", " + email + " ," + address + " ," + phone);
	}

}

public class BuilderPatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		User user = new User.Builder(1,"Sonia").setAddress("pune").setEmail("sonia@gmail.com").build();
		user.show();

	}

}
