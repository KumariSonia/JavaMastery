package com.lti.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

//Given a list of transactions , find total transaction amount per category

public class Question12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Transaction> list = Arrays.asList(new Transaction("Food",100),
				new Transaction("Food",100),
				new Transaction("Food",200),
				new Transaction("Food",150),
				new Transaction("Shopping",300),
				new Transaction("Shopping",250),
				new Transaction("Shopping",100),
				new Transaction("Utilities",400),
				new Transaction("Utilities",300),
				new Transaction("Entertainment",500),
				new Transaction("Entertainment",200),
				new Transaction("Travel",700),
				new Transaction("Travel",300)
				);
		
		Map<String,Integer> transactionPerCategory = 
				
				list.stream().collect(Collectors.groupingBy(Transaction::getCategory,Collectors.summingInt(Transaction::getAmount)));
		
		System.out.println(transactionPerCategory);
		
	}

}

class Transaction {
	private String category;
	private int amount;

	public Transaction(String category, int amount) {
		super();
		this.category = category;
		this.amount = amount;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "Transaction [category=" + category + ", amount=" + amount + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(amount, category);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Transaction other = (Transaction) obj;
		return amount == other.amount && Objects.equals(category, other.category);
	}

}