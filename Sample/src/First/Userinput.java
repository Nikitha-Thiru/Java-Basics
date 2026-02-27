package First;

//Using scanner to get input from the user. Scanner is also called as User Input. User Input is also called as Scanner.
import java.util.Scanner;

public class Userinput {
	
	public static void main(String[] args) {
		
		//We should take object to get the input from the user.
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter Name : ");
		
		//Need to use "nextLine()" only for String.
		String name = obj.nextLine();
		System.out.println("User Name is " + name);
		
		System.out.println("\nEnter Age : ");
		
		//Need to use "nextInt()" for integer.
		int age = obj.nextInt();
		System.out.println(name + "'s Age is " + age);
		
		
	}

}
