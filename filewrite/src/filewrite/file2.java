package filewrite;
import java.io.BufferedWriter;
import java.io.FileWriter;




public class file2 {
  public static void main(String[]args)
  {
	  try {
		 
	  FileWriter fw =new FileWriter("output.txt",true);
	  BufferedWriter bw = new BufferedWriter(fw);
	  bw.write("hey girl");
	  bw.newLine();
	  bw.write("hii");
	  bw.close();
	  System.out.println("success");
  }
	  catch(Exception e) {
		  System.out.println("problem");
	  }
  }

}
