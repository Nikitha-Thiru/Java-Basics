package Ecapsulation;

public class Main {
	
	public static void main(String[] args) {
		
		//Here we are overriding. Because here we are taking other class's object.
		Sample obj = new Sample();
		obj.setId(19);
		obj.setName("Niki");
		
		System.out.println(obj.getId());
		System.out.println(obj.getName());
		
	}

}
