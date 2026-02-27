package FileHandling;

import java.io.File;

public class DeleteUsingTryCatch {
	
    public static void main(String[] args) {
    	
    	try {
		    File obj = new File("C:\\FS Java\\JavaSample FileHandling\\File.txt");
		    obj.delete();
		    System.out.println("File deleted successfully");
    	}
    	catch(Exception e) {
    		System.out.println("Error occured");
    	}
    	
		
	}

}
