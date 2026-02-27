package Polymorphism;

public class Overriding {
	
	//Method names will be same & arguments will be same but the class name will be different. That is called as Method Overriding.
	
	
	public void animal() {
		System.out.println("Cat says meow");
	}
	
	public static void main(String[] args) {
		
		//Here we are calling the another class
		MeOverriding obj = new MeOverriding();
		obj.animal();
		
		Overriding obj1 = new Overriding();
		obj1.animal();
	}
}
