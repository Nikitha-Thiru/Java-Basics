package First;

//Math method.
public class Mathmethod {
	
	public static void main(String[] args) {
		
		System.out.println(Math.abs(-90)); //Absolute. Prints only the positive numbers.
		System.out.println(Math.round(56.7));
		System.out.println(Math.random());
		System.out.println(Math.round(Math.random()*1000)); //rounding off the random number by multiplying to get 2 digits(100) value. 3 digits(1000) value. 4 digits(10000), etc,..
		System.out.println(Math.ceil(89.5)); //Prints after 89
		System.out.println(Math.floor(89.5)); //Prints before 89 or prints 89 based on the decimal value.
		System.out.println(Math.sqrt(81));
		System.out.println(Math.PI); //Generates Pi value.
		
	}

}
