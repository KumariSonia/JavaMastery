package LearningUdemy.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Group prouduct by category

class Product {
	private String productName;
	private String Category;

	public Product(String productName, String category) {
		super();
		this.productName = productName;
		Category = category;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getCategory() {
		return Category;
	}

	public void setCategory(String category) {
		Category = category;
	}

	@Override
	public String toString() {
		return "Product [productName=" + productName + ", Category=" + Category + "]";
	}
	
	

}

public class GroupingProductExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Product> products = Arrays.asList(new Product("Laptop", "Electronics"), new Product("Shirt", "Clothing"),
				new Product("Mobile", "Electronics"), new Product("Jeans", "Clothing"));

		Map<String, Long> productByCatogry = products.stream().collect(Collectors.groupingBy(Product::getCategory,Collectors.counting()));
		
		System.out.println(productByCatogry);

	}

}
