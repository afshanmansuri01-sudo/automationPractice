package Package.datadriventestin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.mysql.cj.jdbc.Driver;

public class InsertDataInsideDataBase3 {

	public static void main(String[] args) {
		Connection conn = null;
        java.sql.Statement stat = null;
        WebDriver driver = null;

        try {
            // ----------- Part 1: Selenium with Chrome Options ------------
            final Map<String, Object> chromePrefs = new HashMap<>();
            chromePrefs.put("credentials_enable_service", false);
            chromePrefs.put("profile.password_manager_enabled", false);
            chromePrefs.put("profile.password_manager_leak_detection", false);

            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.setExperimentalOption("prefs", chromePrefs);

            driver = new ChromeDriver(chromeOptions);
            driver.get("http://49.249.28.218:8091/dashboard/projects");

            // Login
            driver.findElement(By.id("username")).sendKeys("rmgyantra");
            driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            // ----------- Part 2: Database Insertion ------------
            Driver driverRef = new Driver();
            DriverManager.registerDriver(driverRef);

            // Connect to ninza_hrm DB
            conn = DriverManager.getConnection(
            		"jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");

             stat = conn.createStatement();

            // Insert into actual project table
            String query = "INSERT INTO project VALUES "
                    + "('NH_PROJ_100','MeeMumbaikar2','2025-08-29','JAA5','Running','0');";

            int res = stat.executeUpdate(query);
            System.out.println("Rows inserted: " + res);

            // Refresh project page to check UI
            driver.navigate().refresh();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Clean up JDBC resources
            try {
                if (stat != null) stat.close();
                if (conn != null) conn.close();
                if (driver != null) driver.quit();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

	}


