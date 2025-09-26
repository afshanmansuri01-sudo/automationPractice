package Package.datadriventestin;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MeeMumbaikar_CRM {
	public static void main(String[] args) {
		 WebDriver d = new ChromeDriver();
		 d.manage().window().maximize();
		 d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 
		 
		 d.get("https://crmaccess.vtiger.com/log-in/");
		
		
	}

}
