package ExceptionHandling;

public class NumberFormat {
	
	public static void main(String[] args) {
		
		String s = "1234";
		System.out.println(s+5);
		
		int i = Integer.parseInt(s);
		System.out.println(i+5);
		
		String a = "1234ijklmn";
		int j = Integer.parseInt(a);
		
		System.out.println(j+5);
		
	}

}
