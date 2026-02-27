package Practice;

import java.util.ArrayList;

public class LeftStar {
	
	public static void main(String[] args) {
	
	    ArrayList<Integer> obj = new ArrayList<Integer>();
    
        obj.add(1);
        obj.add(2);
        obj.add(3);
        obj.add(4);
        obj.add(5);


        int num = 5;
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
                if (j <= num - i) 
                    System.out.print(" ");
                else 
                    System.out.print("*");
            }
            System.out.println();
        }
    
    
	}

}
