package Inheritance;

public class Child2 extends Mother {
	
	    public void Education() {
		    System.out.println("IT");
	    }

    public static void main(String[] args) {
    	Child2 obj = new Child2();
	    obj.Education();
	    obj.food();
    }

}
