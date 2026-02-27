package Practice;

public class EvenOdd {
	
    public static void main(String[] args) {
		
		for (int i = 0; i <= 15; i++) {
            if (i % 2 == 0) {
                System.out.print(i + "\n");
            }
        }
		
		System.out.println();
		
		
		for (int i = 1; i <= 15; i++) {
            if (i % 2 != 0) {
                System.out.print(i + "\n");
            }
        }
		
		
	}

}
