package DataStructures.Linear;

import java.util.ArrayList;

public class Arraylist {
	
    public static void main(String[] args) {
		
		ArrayList obj = new ArrayList();
		obj.add("White"); //STring
		obj.add(19); //Integer
		obj.add(19); //Duplicate values.
		obj.add(false); //Can store true or false value
		obj.add('N'); //Can store character
		obj.remove(0); //Remove elements using index value
		obj.set(0, "Black"); //Replace elements using index values
		System.out.println(obj); //Prints the whole thing
		System.out.println(obj.get(0)); //Get specific value using index
		System.out.println(obj.size()); //Can get size of the array
		
	}

}
