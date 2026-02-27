package DataStructures;

import java.util.LinkedList;

public class Linkedlist {
	
	public static void main(String[] args) {
		
		LinkedList<String> obj = new LinkedList<String>();

	    obj.add("White");
		obj.add("Pink");
		obj.add("Blue");
		obj.add("Gray");
		obj.add("Violet");
		obj.add("Crayon");
		
		obj.addFirst("Green");
		obj.addLast("Yellow");
		
		obj.remove(1);
		
		obj.removeFirst();
		obj.removeLast();
		
		obj.set(3, "Red");
		System.out.println(obj);
		System.out.println(obj.get(2));
		System.out.println(obj.size());
		
		System.out.println(obj.getFirst());
		System.out.println(obj.getLast());
		
		
	}

}
