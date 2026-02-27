package Operators;

public class Logical {
	
	public static void main(String[] args) {
		
		int x = 30;
		int y = 25;
		
		System.out.println((x < y) && (x==y));
		System.out.println((x==y) || (x > y));
		System.out.println(! (x==y) || (x > y));
		System.out.println(! (x==y) && (x < y));
		
	}

}
