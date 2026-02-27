package Practice;

public class Swapvariable {
	
	public static void main(String[] args) {
		
		//In-built method
        String org = "Hello world, hello Java!";
        String first = org.replace("hello", "Hi");
        String second = first.replace("world", "universe");
        System.out.println(second);
        System.out.println("\n");
        
        
        
        String str = "Hey";
        String obj = "Hello";
        String str1 = "L";
        
        str1 = str;
        str = obj;
        obj = str1;
        
        
        System.out.println(str);
        System.out.println(str1);
		
	}

}
