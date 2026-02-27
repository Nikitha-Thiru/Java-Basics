package FileHandling;

import java.util.Scanner;

import java.io.File;
import java.io.FileNotFoundException;

public class Get {
	
    public static void main(String[] args) throws FileNotFoundException {
		
		File obj = new File("C:\\FS Java\\JavaSample FileHandling\\File.txt");
		Scanner scan = new Scanner(obj);
		if (scan.hasNext()) {
			String s = scan.nextLine();
			System.out.println(s);
		}
	
		
	}

}
