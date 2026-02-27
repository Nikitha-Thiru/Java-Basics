package Abstraction;

public class Normal extends Abstract {
	
	public void current() {
		System.out.println(20000);
	}
	
	public void savings() {
		System.out.println(2000);
	}
	
	public static void main(String[] args) {
		Normal obj = new Normal();
		obj.current();
		obj.savings();
		obj.Salary();
		
	}

}

