package Practice;

import java.util.ArrayList;

public class SumArraylist {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> obj = new ArrayList<Integer>();
		
		obj.add(50);
		obj.add(40);
		obj.add(30);
		obj.add(20);
		obj.add(10);
		obj.add(0);
		
		System.out.println(obj);
		
		System.out.println("\nSum of List");
		
//		int sum = 0;
//        for (Integer num : obj) {
//            sum += num;
//        }
//        System.out.println(sum);
		
        
		int sum = 0;
	    for (int i = 0; i < obj.size(); i++) {  
	        sum += obj.get(i);                  
	    }
	    System.out.println(sum);
		
		
	}

}
