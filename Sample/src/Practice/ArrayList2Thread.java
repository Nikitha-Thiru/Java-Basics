package Practice;

import java.util.ArrayList;

public class ArrayList2Thread extends Thread {
	
	public void run() {
		ArrayList<String> obj = new ArrayList<String>();
		obj.add("N");
		obj.add("I");
		obj.add("K");
		obj.add("I");
		
		System.out.println(obj);
	}

}
