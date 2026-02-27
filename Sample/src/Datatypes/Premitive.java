package Datatypes;

public class Premitive {
	
	public static void main(String[] args) {
		
		byte age = 19; //It stores minimal number of values.
		short salary = 30999; //It stores upto 5digit. But the initial digit must be 3 & the end digit should be 9.
		int accno = 1234567890; //It stores upto 10 digits & the initial digit must be 1.
		long adharno = 678901234565678l; //We can give many digits but at the end of after the digit we must give a letter "l" which indicates the long.
		float height = 78.9f; //We must not have more than one decimal digit in float & we should use "f" after the decimal digit which declares float.
		double weight = 78.907; //It is also like float but here, we no need to declare any character after the digits. we can have more digits after the decimal digit.
		char initial = 'n'; //we cannot store more than one letter. Because string is memory leakage.
		boolean isactive = true;
		
		System.out.println(age);
		System.out.println(salary);
		System.out.println(accno);
		System.out.println(adharno);
		System.out.println(height);
		System.out.println(weight);
		System.out.println(initial);
		System.out.println(isactive);
		
	}

}
