package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class Write {
	
    public static void main(String[] args) throws IOException {
		
		FileWriter obj = new FileWriter("C:\\FS Java\\JavaSample FileHandling\\File.txt");
		obj.write("Hey this is Nikitha Here !");
		obj.close();
		
	}

}
