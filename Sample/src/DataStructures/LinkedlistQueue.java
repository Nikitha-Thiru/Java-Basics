package DataStructures;

import java.util.LinkedList;
import java.util.Queue;

public class LinkedlistQueue {
	
	public static void main(String[] args) {
		
		//We cannot use queue directly we can use in ArrayList or in LinkedList. Because we cannot store in a new Queue.
		Queue<Integer> que = new LinkedList<Integer>();
		
		que.add(80);
		que.add(97);
		que.add(99);
		que.add(56);
		que.add(12);
		
		que.poll(); //removes the first element
		System.out.println(que);
		System.out.println(que.isEmpty());
		System.out.println(que.peek()); //Prints top most value
		
	}

}
