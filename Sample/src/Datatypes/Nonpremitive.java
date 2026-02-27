package Datatypes;
//Must import class to use Array
import java.util.Arrays;

public class Nonpremitive {
	public static void main(String[] args) {
	  //String
	  String name = "Niki";
	  System.out.println(name);
	
	  //Array. It only stores the similar data type in an array.
	  String [] color = {"Pink", "Red", "White"};
	  System.out.println(Arrays.toString(color));
	  //Here we are accessing the array by its index value.
	  System.out.println(color[0]);
	  
	  int [] num = {1, 6, 7 , 8};
	  System.out.println(Arrays.toString(num));
	  System.out.println(num[2]);
	
	}
}
