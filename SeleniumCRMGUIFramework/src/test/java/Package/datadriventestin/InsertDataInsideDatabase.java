package Package.datadriventestin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.mysql.cj.jdbc.Driver;

public class InsertDataInsideDatabase {

	public static void main(String[] args) throws SQLException {
		
		
		
		// ----------- Part 1: Selenium with Chrome Options ------------
        final Map<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        chromePrefs.put("profile.password_manager_leak_detection", false);

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.setExperimentalOption("prefs", chromePrefs);

        WebDriver driver = new ChromeDriver(chromeOptions);
        
        driver.get("http://49.249.28.218:8091/dashboard/projects");
        driver.findElement(By.id("username")).sendKeys("rmgyantra");
        driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

		
		
		
		
		
		
		
		//part 2 DATABASE insertion
		Driver driverref = new Driver();
		DriverManager.registerDriver(driverref);
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:8091/ninza_hrm","rmgyanta","rmgy@9999");//need correction
		Statement stat= conn.createStatement();
		int res = stat.executeUpdate("insert into project values('NH_PROJ_077','MeeMumbaikar','2025/08/29','JAA5','Running','7');");
		//System.out.println(res);p
		
		//conn.close();

		

	}

}
