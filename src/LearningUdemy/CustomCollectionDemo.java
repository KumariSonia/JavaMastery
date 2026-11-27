package LearningUdemy;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;

class CustomStringList extends AbstractList<String> {

	private String[] elements = new String[5];
	private int size = 0;

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}

	@Override
	public boolean addAll(Collection<? extends String> c) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public String get(int index) {
		// TODO Auto-generated method stub
		checkIndex(index);
		return elements[index];
	}

	@Override
	public boolean add(String element) {
		// TODO Auto-generated method stub
		ensureCapacity();
		elements[size++] = element;
		return true;
	}

	@Override
	public String remove(int index) {
		// TODO Auto-generated method stub
		checkIndex(index);
		String removed = elements[index];

		for (int i = 0; i < size - 1; i++) {
			elements[i] = elements[i + 1];
		}

		elements[--size] = null;
		return removed;
	}

	private void ensureCapacity() {
		if (size == elements.length) {
			elements = Arrays.copyOf(elements, elements.length * 2);
		}
	}

	private void checkIndex(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Invalix index " + index);
		}
	}
}

public class CustomCollectionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CustomStringList list = new CustomStringList();
		
		list.add("Sonia");
		list.add("Pranay");
		list.add("Avi");
		
		System.out.println("after adding list "+list);
		
		list.remove("Avi");
		
		System.out.println("after removing list "+list);
		String str= null;
		
		System.out.println("equals() = null = "+ str.equals(null));

	}

}
