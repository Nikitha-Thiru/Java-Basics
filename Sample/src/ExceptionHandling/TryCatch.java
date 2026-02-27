package ExceptionHandling;

public class TryCatch {
	
	public static void main(String[] args) {
		
		System.out.println("Hello");
		
		
		try {
			System.out.println(10/0);
		}
		catch(Exception e) {
			e.printStackTrace();
			System.out.println("Everyone");
		}
		
		
		
	}

}
