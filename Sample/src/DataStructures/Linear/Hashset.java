package DataStructures.Linear;

import java.util.HashSet;

public class Hashset {
	
    public static void main(String[] args) {
		
		HashSet<String> hash = new HashSet<String>();
		hash.add("White");
		hash.add("Blue");
		hash.add("Red");
		hash.add("Black");
		hash.add("Pastol");
		hash.add("Violet");
		hash.add("Crayon");
		
		hash.add("Blue"); //Does not print duplicate values
		
		System.out.println(hash);
		
		hash.remove("Pastol"); //Can remove by values
		System.out.println(hash);
		
		System.out.println(hash.contains("Red"));
		System.out.println(hash.isEmpty());
		System.out.println(hash.size());
		
		}

}
