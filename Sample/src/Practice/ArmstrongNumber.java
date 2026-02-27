package Practice;

//Armstrong Number : When we Cube & Add a each digit in a number it must return the same number. 
public class ArmstrongNumber {
	
	public static void main(String[] args) {

		int num = 453;

		int original = num;
		int sum = 0;

		while (num > 0) {
		    int digit = num % 10;
		    sum = sum + digit * digit * digit;
		    num = num / 10;
		}


		if (sum == original) {
		    System.out.println(original + " is Armstrong!");
		} else {
		    System.out.println(original + " NOT Armstrong");
		}

	}
	
	
}
