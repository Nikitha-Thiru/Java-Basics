package ExceptionHandling;

import java.util.ArrayList;

public class Arraylist {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> arr = new ArrayList<Integer>();
		arr.add(20);
		arr.add(22);
		arr.add(89);
		arr.add(34);
		arr.add(78);
		
		System.out.println(arr);
		
		System.out.println(arr.get(9));
		
	}

}
