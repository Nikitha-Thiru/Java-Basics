package DataStructures.Linear;

import java.util.ArrayList;

public class Genrics {
	
    public static void main(String[] args) {
		
		//Generics is nothing but a condition to have only to have that type of data types. "<String>" is a genrics here
		ArrayList<String> obj = new ArrayList<String>();
		
		obj.add("White");
		obj.add("Pink");
		obj.add("Blue");
		obj.add("Gray");
		obj.add("Violet");
		obj.add("Crayon");
		obj.remove(1);
		obj.set(3, "Red");
		System.out.println(obj);
		System.out.println(obj.get(2));
		System.out.println(obj.size());
		
	}

}
