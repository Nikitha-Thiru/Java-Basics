package MultiThreading;

public class Thread3 extends Thread {
	
    public void run() {
		
		for (int i = 1 ; i <= 5; i++) {
			System.out.println("Thread 3 " + i);
		}
		
		
	}

}
