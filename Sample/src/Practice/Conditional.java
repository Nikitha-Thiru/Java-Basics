package Practice;

public class Conditional {
	
	public static void main(String[] args) {
		
		
		//Using if else statement.
		int a = 2004;
		
		if(a % 4 == 0) {
			System.out.println("Leap Year");
		}
		else {
			System.out.println("Not a Leap Year");
		}
		
		
		
		
		//Using switch statement.
		char vowel = 'o';
		
		switch(vowel) {
		
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
			System.out.println("Its a vowel");
			break;
		default:
			System.out.println("Its not a vowel");
		
		}
		
	}

}
