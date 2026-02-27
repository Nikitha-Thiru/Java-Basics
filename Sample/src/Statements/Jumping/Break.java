package Statements.Jumping;

public class Break {
	
    public static void main(String[] args) {
		
		for (int i = 0; i <= 10; i++) {
			
			if(i==4) {
				break; //break is a jumping statement. It prints upto the condition in the loop.
			}
			System.out.println(i);
			
		}
		
	}

}
