package MultiThreading;

public class Mains {
	
	//Here it is a main method so we need static here.
	public static void main(String[] args) {
		
		Thread1 t1 = new Thread1();
		Thread2 t2 = new Thread2();
		Thread3 t3 = new Thread3();
		
		t1.start();
		t2.start();
		t3.start();
		
		System.out.println("The Main Thread is Running");
		
	}

}
