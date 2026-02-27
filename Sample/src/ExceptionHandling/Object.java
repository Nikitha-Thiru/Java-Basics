package ExceptionHandling;

import java.util.Scanner;

public class Object {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("hello");
		
		try {
		System.out.println("enter a num");
		int a = scan.nextInt();
		
		}catch(Exception e ) {
			e.printStackTrace();
		}
		
		System.out.println("enter age");
		
		
	}

}
