package StringMethods;

//In string methods we can't directly remove or add the strings like we do in JavaScript using index method (like removing strings from this to that).
public class NormalString {
	
    public static void main(String[] args) {
		
		//Prints length of the string.
		String a = "Niki";
		System.out.println(a.length());
		
		//Concatinates the two strings.
		String b = "Niki";
		String b1 = "tha";
		System.out.println(b.concat(b1));
	    
		//to print the string's element using index value.
		String c = "Kalpz";
		System.out.println(c.charAt(1));
		
		//to change the string to upper case.
		String upper = "Vijay";
		System.out.println(upper.toUpperCase());
		
		//to change the string to lower case.
		String lower = "JAYa";
		System.out.println(lower.toLowerCase());
		
		//To replace the string.
		String d = "I hate java. Coz Java codes are too long";
		System.out.println(d.replace("java", "python"));
		System.out.println(d.replaceAll("java", "C#")); //There is no difference between replace & replaceAll.
		System.out.println(d.replaceFirst("java", "R"));
		
		
	}


}
