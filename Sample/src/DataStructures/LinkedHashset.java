package DataStructures;

//Prints in order
import java.util.LinkedHashSet;

public class LinkedHashset {
	
public static void main(String[] args) {
		
		LinkedHashSet<String> hash = new LinkedHashSet<String>();
		hash.add("White");
		hash.add("Blue");
		hash.add("Red");
		hash.add("Black");
		hash.add("Pastol");
		hash.add("Violet");
		hash.add("Crayon");
		
		hash.add("Violet"); //Does not allow duplicate values.
		
		System.out.println(hash);
		
		hash.remove("Pastol"); //Can remove by values
		System.out.println(hash);
		
		System.out.println(hash.contains("Red"));
		System.out.println(hash.isEmpty());
		System.out.println(hash.size());
		
		}

}
