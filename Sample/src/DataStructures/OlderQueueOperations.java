package DataStructures;

import java.util.ArrayDeque;
import java.util.Deque;

public class OlderQueueOperations {
	
	public static void main(String[] args) {
		
		Deque<String> dq = new ArrayDeque<>();
		
		dq.addFirst("White");
		dq.addFirst("Pastol");
		dq.addLast("Red");
		dq.addLast("Blue");
		dq.addLast("Crayon");
		
		System.out.println(dq);
		
		dq.removeFirst();
		dq.removeLast();
		
		System.out.println(dq);
		
		
		
	}

}
