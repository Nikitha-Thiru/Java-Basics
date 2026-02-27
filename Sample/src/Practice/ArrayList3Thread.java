package Practice;

import java.util.HashMap;

public class ArrayList3Thread extends Thread {
	
	public void run() {
		
		HashMap<String, Integer> map = new HashMap<String, Integer>();
		map.put("ID" , 222306104);
		map.put("Percentage" , 76);
		map.put("CGPA" , 8);
		map.put("Vowels" , 10);
		
		System.out.println(map);
		
	}

}
