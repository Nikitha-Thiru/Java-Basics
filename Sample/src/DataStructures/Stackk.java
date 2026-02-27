package DataStructures;

import java.util.Stack;

public class Stackk {
	
	public static void main(String[] args) {
		
		Stack<Integer> obj = new Stack<Integer>();
		
		obj.push(99);
		obj.push(97);
		obj.push(95);
		obj.push(93);
		obj.push(91);
		obj.push(89);
		
		obj.pop(); //Removes the last element.
		
		System.out.println(obj);
		System.out.println(obj.peek()); //Check which
		System.out.println(obj.isEmpty());
		
	}

}
