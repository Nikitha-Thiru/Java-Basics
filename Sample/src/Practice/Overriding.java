package Practice;

//Here instead of extending the class, we took object for the another class.
public class Overriding {
	
	public void flower() {
		System.out.println("Lily");
	}
	
	public static void main(String[] args) {
		
		Overriding obj = new Overriding();
		obj.flower();
		
		Meoverriding obj1 = new Meoverriding();
		obj1.flower();
	}

}


