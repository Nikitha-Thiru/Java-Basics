package MultiThreading;

public class Thread1 extends Thread {
	
	//In Thread1, Thread2 & Thread3  --> Works as a sub-method so we don't need static in a method.
	public void run() {
		
		for (int i = 1 ; i <= 5; i++) {
			System.out.println("Thread 1 " + i);
		}
		
		
	}

}
