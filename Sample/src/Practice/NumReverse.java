package Practice;

public class NumReverse {
	
	public static int reverseNumber(int num) {
		
	    int reversed = 0;
	    
	    while (num > 0) {
	        reversed = reversed * 10 + num % 10;
	        num = num / 10;  
	    }
	    return reversed;
	    
	}

	public static void main(String[] args) {
		
	    int number = 1234;
	    int result = reverseNumber(number);
	    
	    System.out.println("Original: " + number);
	    System.out.println("Reversed: " + result);  
	    
	}
	

}
