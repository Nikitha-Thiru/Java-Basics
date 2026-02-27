package Practice;

import java.util.ArrayList;

public class ArrayListThread extends Thread{
	
	public void run() {
		ArrayList<Integer> obj = new ArrayList<Integer>();
		obj.add(10);
		obj.add(20);
		obj.add(30);
		obj.add(40);
		
		System.out.println(obj);
	}

}
