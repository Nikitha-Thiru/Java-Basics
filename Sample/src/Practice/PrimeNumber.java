package Practice;

public class PrimeNumber {
	
	public static void main(String[] args)  {
		
		int num = 17;
        boolean prime = true;
        
        for(int i = 2; i < num; i++) {
            if(num % i == 0) {
                prime = false;
                break;
            }
        }
        
        System.out.println(num + " is " + (prime ? "prime" : "not prime"));
		
	}

}
