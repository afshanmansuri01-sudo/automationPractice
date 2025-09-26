package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class SeleniumTestReadDataFromRunTime {

	@Test
	public void seleniumTest() throws IOException
	{
		//we have to take data from CMD
				
				 Properties p = new Properties();
				 
				  String BROWSER=p.getProperty("browser" );
				  String URL=p.getProperty("url");
				  String USERNAME=p.getProperty("username");
				  String PASSWORD=p.getProperty("password");
				  
				 
				 
		
		
		WebDriver d= null;
    
    
    if(BROWSER.equals("chrome")) {
    	d= new ChromeDriver();
    } 
    else if (BROWSER.equals("firefox")) {
    	d= new FirefoxDriver();
    }
    else if (BROWSER.equals("edge")) {
    	d= new EdgeDriver();
    } else {d= new ChromeDriver();}
     d = new ChromeDriver();
     
    d.get(URL);
    
    
    d.findElement(By.name("username")).sendKeys(USERNAME);
	  d.findElement(By.name("password")).sendKeys(PASSWORD);
	  d.findElement(By.name("submitButton")).click();
	  d.findElement(By.linkText("organization")).click();
	  
    
    
    d.quit();
    
		 
		
		
		
	}


}
