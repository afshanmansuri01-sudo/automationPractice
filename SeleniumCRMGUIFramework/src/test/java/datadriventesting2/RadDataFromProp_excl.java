package datadriventesting2;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RadDataFromProp_excl {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		
		//step 1 read data from properties file
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\P2data.properties");
		Properties p = new Properties();
		p.load(fis);
		String URL       = p.getProperty("url");
		 String EMAIL    = p.getProperty("email");
		 String PASSWORD = p.getProperty("password");
		 
		 // step 2 read data from excel file 
		 FileInputStream fis2 = new FileInputStream("C:\\Users\\DELL\\Desktop\\P2data.xlsx");
		 Workbook wb = WorkbookFactory.create(fis2);
		 
		Sheet sh =  wb.getSheet("P2data");
		Row row = sh.getRow(1);
		
		String Firstname = row.getCell(0).getStringCellValue();
		String surname = row.getCell(1).getStringCellValue();
		
		
		
		DataFormatter df = new DataFormatter();
		String mobno = df.formatCellValue(row.getCell(2));
		
		
		
		//String mobno = row.getCell(2).getStringCellValue();
	    String newpassword= row.getCell(3).getStringCellValue();
		    
		    
		    
WebDriver d = new ChromeDriver();
d.manage().window().maximize();
d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

d.get(URL);
Thread.sleep(1000);

d.findElement(By.id("email")).sendKeys(EMAIL);
d.findElement(By.id("pass")).sendKeys(PASSWORD);
d.findElement(By.xpath("//a[text()='Create new account']")).click();

WebDriverWait wait = new WebDriverWait(d,Duration.ofSeconds(15));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")));

d.findElement(By.name("firstname")).sendKeys(Firstname);
d.findElement(By.name("lastname")).sendKeys(surname);
d.findElement(By.name("reg_email__")).sendKeys(mobno);
d.findElement(By.name("reg_passwd__")).sendKeys(newpassword);
d.findElement(By.name("websubmit")).click();

System.out.println("Data entered successfully from Excel file!");
wb.close();
fis2.close();
//d.close();


}}
