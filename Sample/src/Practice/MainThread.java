package Practice;

public class MainThread {
	
	public static void main(String[] args) {
		
		ArrayListThread at1 = new ArrayListThread();
		ArrayList2Thread at2 = new ArrayList2Thread();
		ArrayList3Thread at3 = new ArrayList3Thread();
		
		at1.start();
		at2.start();
		at3.start();
		
		System.out.println("Now the Thread is Started");
		
	}

}
