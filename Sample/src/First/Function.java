package First;

public class Function {
	
	//parameters/arguments passing in the parenthesis.
	//To add, subtract, multiply, divide & modulus two numbers using function.
	public static int addnums (int a, int b) {
		return a + b;
	}
	
	public static int subnums (int a, int b) {
		return a - b;
	}
	
	public static int multiplynums (int a, int b) {
		return a * b;
	}
	
	public static int dividenums (int a, int b) {
		return a / b;
	}
	
	public static int modulusnums (int a, int b) {
		return a % b;
	}
	
	public static String str (String a, String b) {
		return a + b;
	}
	
	
	public static void main(String[] agrs) {
		
		int add = addnums(10, 12);
		System.out.println(add);
		
		int sub = subnums(20, 19);
		System.out.println(sub);
		
		int multiply = multiplynums(8, 4);
		System.out.println(multiply);
		
		int divide = dividenums(40, 2);
		System.out.println(divide);
		
		int mod = modulusnums(50, 3);
		System.out.println(mod);
		
		String stradd = str("Niki", "tha");
		System.out.println(stradd);
		
		
	}
	

}
