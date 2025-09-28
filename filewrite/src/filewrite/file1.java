//import java.io.FileWriter;
package filewrite;
import java.io.FileWriter;

public class file1 {

	public static void main(String[] args) {
		
		try {
			
			FileWriter fw = new FileWriter("output.txt",true);//for appending the text,to add true command
			fw.write("hello world");
			fw.append("hey you");
			fw.close();
			System.out.println("successful");
		}
		
		catch(Exception e){
			System.out.println("problem occured");
		}
	}
}
