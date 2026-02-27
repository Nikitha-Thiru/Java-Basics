package Polymorphism;

public class Overloading {
	
	//Method name and the class name should be same but the arguments should be different. It is called Method Overloading.
	public void stud(int Id) {
		System.out.println(Id);
	}
	
	public void stud(String name) {
		System.out.println(name);
	}
	
	public void stud(short Salary) {
		System.out.println(Salary);
	}
	
	public static void main(String[] args) {
		Overloading obj = new Overloading();
		obj.stud(19);
		obj.stud("Niki");
		obj.stud(50000);
	}

}
