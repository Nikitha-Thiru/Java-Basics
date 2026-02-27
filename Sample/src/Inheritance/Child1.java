package Inheritance;

public class Child1 extends Mother {
	
		public void Education() {
			System.out.println("Medical");
		}
	
	public static void main(String[] args) {
		Child1 obj = new Child1();
		obj.Education();
		obj.food();
	}

}
