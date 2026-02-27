package StringMethods;

public class BufferString {
	
	public static void main(String[] args) {
		
		StringBuffer str = new StringBuffer("Heyy");
		str.append(" Look Here !");
		System.out.println(str);
		
		StringBuffer str1 = new StringBuffer("Peope");
		str1.insert(4, "l");
		System.out.println(str1);
		
		StringBuffer str2 = new StringBuffer("Heyy Babe");
		str2.delete(2, 3);
		System.out.println(str2);
		
		StringBuffer string = new StringBuffer("Hillo");
		string.replace(1, 2, "e");
		System.out.println(string);
		
		StringBuffer obj = new StringBuffer("Vowel");
		obj.reverse();
		System.out.println(obj);
		
		
	}

}
