package datadriventesting2;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NinzaPropExcl {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		
		WebDriver d= new ChromeDriver();
		
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\P2data.properties");
		Properties p = new Properties();
		p.load(fis);
		String URL=  p.getProperty("urlN");
		String USERNAME = p.getProperty("usernameN");
		String PASSWORD = p.getProperty("passwordN");
		
		
		
		
		d.get(URL);
		d.findElement(By.name("username")).sendKeys(USERNAME);
		d.findElement(By.name("password")).sendKeys(PASSWORD);
		
		d.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		
	}

}
