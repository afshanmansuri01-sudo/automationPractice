package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class SampleDataDriventesting2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		//step1: get the java re presentation object of the physical file 
				FileInputStream fis = new FileInputStream("C:\\\\Users\\\\DELL\\\\Desktop\\\\commondata2.properties");
				
				
				
				
				
		//step2: using propeties class, load all the keys
				
				  Properties p = new Properties();
				  p.load(fis);
				  String BROWSER=p.getProperty("browser" );
				  String URL=p.getProperty("url");
				  String USERNAME=p.getProperty("username");
				  String PASSWORD=p.getProperty("password");
				  
				  WebDriver d = new FirefoxDriver();
				  d.findElement(By.name("username")).sendKeys(USERNAME);
				  d.findElement(By.name("password")).sendKeys(PASSWORD);
				  d.findElement(By.name("submitButton")).click();
				   d.findElement(By.name("organisation")).click();//any module name
				   
				   d.quit();
				  
				   //this is sample program  if we try to chnage the browser here with changing in  propeties file it will not be able how n why lets see
				   //cross browser
				  
				  
	}

}
