package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowssing {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		// step1: get the java re presentation object of the physical file
		FileInputStream fis = new FileInputStream("C:\\\\Users\\\\DELL\\\\Desktop\\\\commondata2.properties");

//step2: using propeties class, load all the keys

		Properties p = new Properties();
		p.load(fis);
		String BROWSER = p.getProperty("browser");
		String URL = p.getProperty("url");
		String USERNAME = p.getProperty("username");
		String PASSWORD = p.getProperty("password");

		Scanner s = new Scanner(System.in);
		System.out.println("enter the browser ");
		String browser = s.next();

		WebDriver d = null;

		if (browser.equals("chrome")) {
			d = new ChromeDriver();
		} else if (browser.equals("firefox")) {
			d = new FirefoxDriver();
		} else if (browser.equals("edge")) {
			d = new EdgeDriver();
		} else {
			d = new ChromeDriver();
		}
		d = new ChromeDriver();
		d.get(URL);
		d.findElement(By.name("username")).sendKeys(USERNAME);
		d.findElement(By.name("password")).sendKeys(PASSWORD);
		d.findElement(By.name("submitButton")).click();

	}

//*******code for cross browser //*******

// there should not be any manual intervation  while automation. for that make sure we shoukd not  ask browser from scanner class,
//insted of this we should take data from any external file properties file . in order to achive this there is some change in program
//remove scanner class
//

//step1: get the java re presentation object of the physical file 
//FileInputStream fis = new FileInputStream("C:\\\\Users\\\\DELL\\\\Desktop\\\\commondata2.properties");

//step2: using propeties class, load all the keys
	/*
	 * Properties p = new Properties(); p.load(fis); String
	 * BROWSER=p.getProperty("browser" ); String URL=p.getProperty("url"); String
	 * USERNAME=p.getProperty("username"); String
	 * PASSWORD=p.getProperty("password");
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * Scanner s = new Scanner(System.in); System.out.println("enter the browser ");
	 * String browser = s.next();
	 * 
	 * WebDriver d= null;
	 */

	/*
	 * if(BROWSER.equals("chrome")) { d = new ChromeDriver(); }else
	 * if(BROWSER.equals("firefox")) { d = new FirefoxDriver(); }else
	 * if(BROWSER.equals("edge")) { d = new EdgeDriver(); }else { d = new
	 * ChromeDriver(); }d=new ChromeDriver();
	 * 
	 * d.get(URL);
	 * 
	 * d.findElement(By.name("username")).sendKeys(USERNAME);d.findElement(By.name(
	 * "password")).sendKeys(PASSWORD);d.findElement(By.name("submitButton")).click(
	 * );
	 * 
	 * }
	 */

}// agin we are achiving the RUN TIMR POLYMORPHYSM here but with taking the input
	// from scanner class \
//']]y4za'
