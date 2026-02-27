package DataStructures;

import java.util.LinkedHashMap;

public class LinkedHashmap {
	
public static void main(String[] args) {
		
		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		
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
