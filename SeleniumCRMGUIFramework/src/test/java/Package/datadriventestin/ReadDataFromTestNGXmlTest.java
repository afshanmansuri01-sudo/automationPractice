package Package.datadriventestin;


import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public  class ReadDataFromTestNGXmlTest {

	@Test 
	public void SamleTest(XmlTest test ) {
		System.err.println("execute sampleTest");
		System.out.println(test.getParameter("br"));
		System.out.println(test.getParameter("url"));
		
		
		
		
		
	}
	

}
