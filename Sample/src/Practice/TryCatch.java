package Practice;

import java.util.Scanner;

public class TryCatch {
	
    public static void main(String[] args) {
		
    	Scanner sc = new Scanner(System.in);
		int a = sc.nextLine();
		
		try {
			System.out.println(a);
		}
		catch(Exception e) {
			e.printStackTrace();
			System.out.println("Everyone");
		}
		
		
	}


}
