package LearningUdemy;

import java.util.ArrayList;

class UniqueArrayList<E> extends ArrayList<E>{
	
	@Override
	public boolean add(E e) {
		// TODO Auto-generated method stub
		
		if(this.contains(e)) {
			System.out.println("Duplicate element "+e);
			return false;
		}
		return super.add(e);
	}
	
}

public class UniqueArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		UniqueArrayList<String> list = new UniqueArrayList();
		
		list.add("sonia");
		list.add("moni");
		list.add("preety");
		list.add("sonia");
		list.add("didi");
		
		System.out.println(list);

	}

}
