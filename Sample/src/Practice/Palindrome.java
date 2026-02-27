package Practice;

public class Palindrome {
	
	public static String checkPalindrome(String str) {
		
	    int left = 0;
	    int right = str.length() - 1;
	    
	    while (left < right) {
	        if (str.charAt(left) != str.charAt(right)) {
	            return str + " is not a palindrome";
	        }
	        left++;
	        right--;
	    }
	    return str + " is a palindrome";
	    
	}

	
	public static void main(String[] args) {
		
	    String word = "radar";
	    String result = checkPalindrome(word);
	    System.out.println(result);  
	    
	}
    

}
