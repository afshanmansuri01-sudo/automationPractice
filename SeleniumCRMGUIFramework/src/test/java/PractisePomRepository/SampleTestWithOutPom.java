package PractisePomRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleTestWithOutPom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver  d = new ChromeDriver();
		d.get("http://49.249.28.218:8888/");	
		
WebElement USERNAME = d.findElement(By.name("user_name"));
WebElement PASSWORD = d.findElement(By.name("user_password"));
WebElement LOGIN = d.findElement(By.id("submitButton"));

USERNAME.sendKeys("afshan");
PASSWORD.sendKeys("Afshan@123");

d.navigate().refresh();

USERNAME.sendKeys("afshan");
PASSWORD.sendKeys("Afshan@123");
//LOGIN.click();


	}

}
