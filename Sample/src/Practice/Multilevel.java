package Practice;

public class Multilevel extends Person2 {
	
	public void Teacher() {
        System.out.println("Results of two Students :");
    }

    public static void main(String[] args) {
        Multilevel obj = new Multilevel();
        obj.Teacher();
        obj.Stu1();
        obj.Stu2();
    }

}
