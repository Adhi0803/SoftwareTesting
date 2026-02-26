package fileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileManagement {

	public static void main(String[] args) {
		
		//Create a File
		//Create this reference of the file name and the path mentioned below
		File objFile = new File("ExecutionLog.log");

		try {
			if(objFile.createNewFile()) {
				System.out.println("File created");
				
			}else {
				System.out.println("File already exist");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		
		//Create an object to Write content in the file which was created
	    try {
		   FileWriter objWrite = new FileWriter("ExecutionLog.log");
		   
		   //Write the content and close the file
		   objWrite.write("Test Execution started");
		   objWrite.close();
		   objWrite.write("\nExecution test case number 1");
		   objWrite.close();
		   
	    }catch (IOException e) {
         System.out.println(e.getMessage());				
	}

}
}
