package Statements.Jumping;

public class Contiinue {
	
    public static void main(String[] args) {
		
		for (int i = 0; i <= 10; i++) {
			
			if(i==4) {
				continue; //Continue is a jumping statement. It skips 4 here.
			}
			System.out.println(i);
			
		}
		
	}

}
