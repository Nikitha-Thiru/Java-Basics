package First;

import java.util.Arrays;

public class NormalArray {
	
	public static void main(String[] args) {
		
		String [] arr = {"Blue", "Pastol", "Acrylic"};
		System.out.println(arr.length);
		
		//Ascending order sort. We need to give the array string elements's first letter in capital.
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		
	}

}
