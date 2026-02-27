package Practice;

import java.util.ArrayList;

public class StarArraylist {
	
	public static void main(String[] args) {
		
        ArrayList<Integer> obj = new ArrayList<Integer>();
        
        obj.add(1);
        obj.add(2);
        obj.add(3);
        obj.add(4);
        obj.add(5);

//        int num = 0;
//        for (Integer starz : obj) {
//            num++;  
//            for (int star = 1; star <= num; star++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
        
        
        int num = 5;
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        
        
    }

}
