package Package.datadriventestin;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonCartTest {

	public static void main(String[] args) throws IOException, InterruptedException  {
		// TODO Auto-generated method stub
		  // Step 1: Load Properties File
        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\Desktop\\config.properties");
        Properties prop = new Properties();
        prop.load(fis);

        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");
        String searchItem = prop.getProperty("searchItem");

        // Step 2: Launch Browser
        WebDriver driver = null;
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-notifications"); // disable popups
            driver = new ChromeDriver(options);
        } else {
            System.out.println("Currently only Chrome is supported!");
            System.exit(0);
        }

        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 3: Open Amazon
        driver.get(url);
        
     // Step 3.1: Handle popups immediately after URL load
        try {
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement dismissPopup = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-action-type='DISMISS']"))
            );
            dismissPopup.click();
            System.out.println("Handled popup after URL load.");
        } catch (Exception e) {
            System.out.println("No popup appeared after URL load.");
        }


        // Step 4: Search for Mobile
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox")));
        searchBox.sendKeys(searchItem);
        driver.findElement(By.id("nav-search-submit-button")).click();

        // Step 5: Click on First Mobile Result (using stable locator)
        WebElement firstMobile = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("(//div[@data-component-type='s-search-result']//h2/a)[1]")));
        String productTitle = firstMobile.getText();
        System.out.println("Selected Product: " + productTitle);
        firstMobile.click();

        // Step 6: Switch to new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        // Step 7: Add to Cart
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
        addToCartBtn.click();

        // Step 8: Open Cart
        WebElement cartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-cart")));
        cartBtn.click();

        // Step 9: Verify item in Cart
        boolean itemAdded = driver.findElement(By.xpath("//span[contains(text(),'" + productTitle.split(" ")[0] + "')]"))
                .isDisplayed();

        if (itemAdded) {
            System.out.println("✅ Mobile successfully added to cart!");
        } else {
            System.out.println("❌ Mobile not found in cart!");
        }

        // Step 10: Close Browser
        driver.quit();
    }
}


