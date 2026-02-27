package DataStructures.Linear;

import java.util.HashMap;

public class Hashmap {
	
    public static void main(String[] args) {
		
		HashMap<String, String> map = new HashMap<String, String>();
		
		map.put("India" , "Delhi");
		map.put("Japan", "Tokyo");
		map.put("UK" , "London");
		map.put("Ind" , "Delhi");
		
		map.replace("Ind", "Delhi", "Chennai");
		map.remove("UK");
		
		System.out.println(map);
		System.out.println(map.get("Japan"));
		
	}

}
