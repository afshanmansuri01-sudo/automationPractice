package Package.datadriventestin;

import org.testng.annotations.Test;

public class ReadRunTimeParameterTest {
	@Test
	public void runtimeParameterTest() {
		
		
		String url = System.getProperty("url");
		System.out.println("Env Data==>URL==>"+url);
		
		
		
		
	}

}
