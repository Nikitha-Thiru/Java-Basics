package Practice;

//Inverted right angle triangle

import java.util.ArrayList;

public class OppRightStar {
	
	public static void main(String[] args) {
		
        ArrayList<Integer> obj = new ArrayList<Integer>();
        
        obj.add(1); 
        obj.add(2); 
        obj.add(3); 
        obj.add(4); 
        obj.add(5);
        
        int num = 5;
        for (int i = num; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        
    }

}
