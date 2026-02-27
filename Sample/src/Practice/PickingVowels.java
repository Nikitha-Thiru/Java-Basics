package Practice;

import java.util.Scanner;

public class PickingVowels {
	
	public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        
//        System.out.print("Enter a string: ");
//        String text = sc.nextLine();
//        
//        System.out.println();
//        System.out.println("Vowels: ");
//        for (int i = 0; i < text.length(); i++) {
//            char ch = text.charAt(i);
//            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || 
//            	ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
//                System.out.print(ch +  " ");
//            }
//        }
//        
//        
//        System.out.println("\n\nNon-vowels: ");
//        for (int i = 0; i < text.length(); i++) {
//            char ch = text.charAt(i);
//            if (!(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || 
//                  ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')) {
//                System.out.print(ch + " ");
//            }
//        }
//        
//        sc.close();
		
		String a = "welcome"; 
		int vowels = 0; 
		int nonVowels = 0; 
		 
		for (int i = 0; i < a.length(); i++) { 
		    char ch = a.charAt(i); 
		    if (ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' || ch == 'i' || ch == 'I' || 
		    		ch == 'o' || ch == 'O' || ch == 'u' || ch == 'U') { 
		        vowels++; 
		 
		    } 
		    else { 
		        nonVowels++; 
		    } 
		 
		} 
		System.out.println(vowels); 
		System.out.println(nonVowels);
		  
		  
    }

	
}
