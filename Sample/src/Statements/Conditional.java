package Statements;

public class Conditional {
	
	public static void main(String[] args) {
		
		//if & else
		int Age = 21;
		
		if(Age > 20) {
			System.out.println("Allowed to work");
		}
		else {
			System.out.println("Not allowed to work");
		}
		
		
		
        int AGE = 19;
		
		if(AGE > 20) {
			System.out.println("Allowed to work");
		}
		else {
			System.out.println("Not allowed to work");
		}
		
		
		
		//if, else & else if.
		int age = 20;
		
		if(age > 20) {
			System.out.println("Allowed to work");
		}
		else if(age == 20) {
			System.out.println("Check & allow to work");
		}
		else {
			System.out.println("Not allowed to work");
		}
		
		
		
		//Switch. (If we want to give more conditions for a variable)
		int day = 3;
		
		switch(day) {
		
		case 1:
			System.out.println("\nMonday");
			break; //Used to stop the function execution based on the input
		case 2:
			System.out.println("\nTuesday");
			break;
		case 3:
			System.out.println("\nWednesday");
			break;
		case 4:
			System.out.println("\nThursday");
			break;
		//If there is no input or the input is zero, default executes automatically.	
		default:
			System.out.println("\nNo Day");
			
		}
		
		
	}

}
