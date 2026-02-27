package Constructorss;

public class Copy {
	
	
	String name;
	
	Copy (String str) {
		name = str;
	}
	
	//Passing the constructor in the parameter.
	Copy (Copy str) {
		name = str.name;
	}
	
	
	public static void main(String[] args) {
		
		Copy str1 = new Copy("Kalpz");
		Copy str2 = new Copy(str1);
		System.out.println(str2.name);
		
	}

}
