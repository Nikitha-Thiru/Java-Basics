package Constructorss;

public class Parameterized {
	
	String name;
	int age;
	
	Parameterized (String n, int a){
		name = n;
		age = a;
	}
	
	
	public static void main(String[] args) {
		
		Parameterized obj = new Parameterized("Niki" , 19);
		System.out.println(obj.name);
		System.out.println(obj.age);
		
	}

}
