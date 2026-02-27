package Practice;

import java.util.Scanner;

public class FindLargeNum {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 4 numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        
        int biggest = a; 
        
        if (b > biggest) {
            biggest = b;
        }
        if (c > biggest) {
            biggest = c;
        }
        if (d > biggest) {
            biggest = d;
        }
        
        System.out.println("Biggest number: " + biggest);
        
        sc.close();
    }
	
}
