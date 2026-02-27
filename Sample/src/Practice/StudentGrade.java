package Practice;

import java.util.Scanner;

public class StudentGrade {
	
	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 4 marks:");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        
        int total = m1 + m2 + m3 + m4;
        int average = total / 4;
        
        String grade;
        if (average >= 90) {
            grade = "S";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else {
            grade = "Fail";
        }
        
        System.out.println("Marks: " + m1 + ", " + m2 + ", " + m3 + ", " + m4);
        System.out.println("Average: " + average + " - Grade: " + grade);
        
        sc.close();
		
		
	}

}
