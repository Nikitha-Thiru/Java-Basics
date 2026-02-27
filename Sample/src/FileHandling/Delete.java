package FileHandling;

import java.io.File;

public class Delete {
	
	public static void main(String[] args) {
		
		File obj = new File("C:\\FS Java\\JavaSample FileHandling\\File.txt");
		obj.delete();
		System.out.println("File deleted successfully");
		
	}

}
