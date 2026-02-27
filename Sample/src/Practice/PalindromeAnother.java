package Practice;

public class PalindromeAnother {
	
    public static boolean Check(String str) {
		
	    char [] chars = str.toCharArray();
	    int left = 0;
	    int right = chars.length -1;
	    
	    while (left < right) {
	    	
	    	if (chars[left] != chars[right]) {
	    		return false;
	    	}
	    	left ++;
	    	right --;
	    	
	    }
	    return true;
	    
	}
	
    
	public static void main(String[] args) {
		
		String word = "kiddle";
		System.out.println(word + " is" + (Check(word)? " a palindrome" : " not a palindrome"));
		
	}

}
