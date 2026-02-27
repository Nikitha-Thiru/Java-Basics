package FileHandling;

import java.io.File;
import java.io.IOException;

public class Create {
	
	public static void main(String[] args) throws IOException {
		
		File obj = new File("C:\\FS Java\\JavaSample FileHandling\\File.txt");
		if (obj.createNewFile()) {
			System.out.println("File Created");
		}
		else {
			System.out.println("Error occured");
		}
		
	}

}
