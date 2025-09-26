package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SampleDataDriveTesting {

	public static void main(String[] args) throws IOException {
//step1: get the java re presentation object of the physical file 
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\commondata2.properties");
		
		
		
		
		
//step2: using propeties class, load all the keys
		
		  Properties p = new Properties(); p.load(fis);
		  
		 
		 
		  //step3: get the value based on the key
		  
		  System.out.println(p.getProperty("browser"));
		 
	}

}
