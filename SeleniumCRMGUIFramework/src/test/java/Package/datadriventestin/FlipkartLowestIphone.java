package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
//import java.util.Collections;
//import java.util.HashMap;
import java.util.List;
//import java.util.Map;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartLowestIphone {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		 // Step 1: Read from Excel
        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\TestData.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet("Config");
        
        String browser = sheet.getRow(1).getCell(0).getStringCellValue();
        String url = sheet.getRow(1).getCell(1).getStringCellValue();
        wb.close();

        // Step 2: Launch Browser
        WebDriver driver = null;
        
        if (browser != null && browser.trim().equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else {
            System.out.println("Only Chrome supported. Browser value from Excel: " + browser);
            System.exit(0);
        }
//        if (browser.equalsIgnoreCase("chrome")) {
//            driver = new ChromeDriver();
//        } else {
//            System.out.println("Only Chrome supported");
//            System.exit(0);
//        }

        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 3: Open Flipkart
        driver.get(url);

        // Close login popup if appears
        try {
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'✕')]")));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No login popup");
        }

        // Step 4: Search iPhone
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.name("q")));
        searchBox.sendKeys("iPhone");
        searchBox.sendKeys(Keys.ENTER);
     // Step 5: Fetch all iPhone names and prices
        List<WebElement> names = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
        List<WebElement> prices = driver.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));

        if (names.isEmpty() || prices.isEmpty()) {
            System.out.println("❌ No products found. Locator might have changed.");
            driver.quit();
            return;
        }

        // Step 6: Find lowest price iPhone
        int minPrice = Integer.MAX_VALUE;
        String minPricePhone = "";

        for (int i = 0; i < names.size(); i++) {
            String name = names.get(i).getText();
            String priceText = prices.get(i).getText().replace("₹", "").replace(",", "").trim();

            try {
                int price = Integer.parseInt(priceText);
                if (price < minPrice) {
                    minPrice = price;
                    minPricePhone = name;
                }
            } catch (NumberFormatException e) {
                // skip invalid price
            }
        }

        // Step 7: Print lowest price iPhone
        System.out.println("📱 Lowest Price iPhone: " + minPricePhone + " - ₹" + minPrice);

        
        
        
        
        
        
        
        
		/*
		 * // Step 5: Fetch all iPhone names and prices List<WebElement> names =
		 * driver.findElements(By.xpath("//div[contains(@class,'_4rR01T')]")); if
		 * (names.isEmpty()) { // fallback locator names =
		 * driver.findElements(By.xpath("//a[@class='IRpwTa']")); }
		 * 
		 * List<WebElement> prices =
		 * driver.findElements(By.xpath("//div[contains(@class,'_30jeq3')]"));
		 * 
		 * if (names.isEmpty() || prices.isEmpty()) {
		 * System.out.println("❌ No products found. Locator might have changed.");
		 * driver.quit(); return; }
		 */


		/*
		 * // Step 5: Fetch all iPhone names and prices List<WebElement> names =
		 * wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
		 * By.xpath("//div[contains(@class,'_4rR01T')]"))); List<WebElement> prices =
		 * driver.findElements(By.xpath("//div[contains(@class,'_30jeq3')]"));
		 * 
		 * Map<Integer, String> priceNameMap = new HashMap<>(); for (int i = 0; i <
		 * names.size() && i < prices.size(); i++) { String name =
		 * names.get(i).getText(); String priceText =
		 * prices.get(i).getText().replace("₹", "").replace(",", "").trim(); int price =
		 * Integer.parseInt(priceText); priceNameMap.put(price, name); }
		 */

       /* // Step 6: Find lowest price iPhone
        int lowest = Collections.min(priceNameMap.keySet());
        String lowestIphone = priceNameMap.get(lowest);

        System.out.println("📱 Lowest Price iPhone: " + lowestIphone + " → ₹" + lowest);

        driver*///.quit();
    }

		
		
		
		

	}


