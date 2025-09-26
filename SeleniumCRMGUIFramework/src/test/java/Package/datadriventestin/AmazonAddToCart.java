package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonAddToCart {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub 
		// Step 1: Load Properties File
        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\amazonConfig.properties");
        Properties prop = new Properties();
        prop.load(fis);

        String browser = prop.getProperty("browser");
        String url = prop.getProperty("appUrl");
        String searchItem = prop.getProperty("searchItem");

        WebDriver driver = null;

        // Step 2: Launch Browser
        if (browser != null && browser.trim().equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else {
            System.out.println("Only Chrome supported. Browser value from Properties: " + browser);
            System.exit(0);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // Step 3: Open Amazon
        driver.get(url);
        
        
        //
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement popupBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@aria-labelledby='attach-sidesheet-continue-shopping-button-announce' or " +
                         "@aria-labelledby='attach-close_sideSheet-link']")));
            popupBtn.click();
            System.out.println("✅ Startup popup handled");
        } catch (Exception e) {
            System.out.println("ℹ️ No startup popup appeared");
        }


        // Step 4: Search Item
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys(searchItem);
        searchBox.sendKeys(Keys.ENTER);

        // Step 5: Select First Mobile
        List<WebElement> results = driver.findElements(By.xpath("//div[@data-component-type='s-search-result']//h2/a"));
        if (results.size() > 0) {
            results.get(0).click(); // click on first result
        } else {
            System.out.println("❌ No search results found.");
            driver.quit();
            return;
        }

        // Switch to new tab
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }

        // Step 6: Add to Cart
        WebElement addToCart = driver.findElement(By.id("add-to-cart-button"));
        addToCart.click();

        Thread.sleep(3000); // wait to process cart action

        // Step 7: Update Quantity to 2
        try {
            WebElement qtyDropdown = driver.findElement(By.name("quantity"));
            qtyDropdown.click();
            WebElement qty2 = driver.findElement(By.xpath("//option[@value='2']"));
            qty2.click();
        } catch (Exception e) {
            System.out.println("⚠ Quantity dropdown not available, continuing...");
        }

        // Step 8: Fetch Cart Info
        String cartCount = driver.findElement(By.id("nav-cart-count")).getText();

        // Step 9: Write Back Data to Excel
        String excelPath = "C:\\Users\\DELL\\Desktop\\AmazonCartData.xlsx";
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("CartData");

        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("Searched Item");
        row.createCell(1).setCellValue("Cart Quantity");

        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue(searchItem);
        row1.createCell(1).setCellValue(cartCount);

        FileOutputStream fos = new FileOutputStream(excelPath);
        wb.write(fos);
        fos.close();
        wb.close();

        System.out.println("✅ Data written to Excel: " + excelPath);

        // Step 10: Close Browser
        driver.quit();
    }

		
		
		
		
		
		
		
		

	}


