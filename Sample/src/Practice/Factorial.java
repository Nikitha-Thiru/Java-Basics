package Practice;

import java.util.Scanner;

public class Factorial {
	
	public static void main(String[] args) {
		
        Scanner scan = new Scanner(System.in);  
        
        System.out.print("Enter a number: ");  
        int num = scan.nextInt();  
        
        long org = 1; 
        for (int i = 1; i <= num; i++) {
            org = org * i;  
        }
        
        System.out.println(num + "! = " + org);  
        scan.close();
        
		
	}

}
