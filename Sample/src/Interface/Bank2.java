package Interface;

//It is an normal class. Here we are implementing Interface class. implements is a keyword for Interface instead of using extends.
public class Bank2 implements Bank1 {
	
	public void current() {
		System.out.println(20000);
	}
	
	public void savings() {
		System.out.println(2000);
	}
	
	public static void main(String[] args) {
		Bank2 obj = new Bank2();
		obj.current();
		obj.savings();
	}

}
