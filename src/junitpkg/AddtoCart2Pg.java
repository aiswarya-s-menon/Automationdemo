package junitpkg;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddtoCart2Pg {

    ChromeDriver driver;
    WebDriverWait wait;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void addFirstBookToCart() throws Exception {

        // Search for books
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        searchBox.sendKeys("books");
        driver.findElement(By.id("nav-search-submit-button")).click();
        
        driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);
        driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);
        driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);
        driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);
        driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);
        driver.findElement(By.tagName("body")).sendKeys(Keys.ARROW_DOWN);


        // Click FIRST BOOK IMAGE (not sponsored title)
        
        Thread.sleep(2000);   // wait 2 seconds before click

        WebElement firstBook = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//img[@data-image-latency='s-product-image'])[1]")));
        firstBook.click();
        
        
        
        String parentTab = driver.getWindowHandle();

        for (String tab : driver.getWindowHandles()) {
            if (!tab.equals(parentTab)) {
                driver.switchTo().window(tab);
                break;
            }
        }

        // -------- SCROLL DOWN PRODUCT PAGE --------
        WebElement body = driver.findElement(By.tagName("body"));

        for (int i = 0; i <1; i++) {
            body.sendKeys(Keys.PAGE_DOWN);
            Thread.sleep(4000);
        }
        
        //WebElement qtyDropdown = wait.until(
          //      ExpectedConditions.elementToBeClickable(By.id("quantity")));

        // ---------- CHANGE QUANTITY TO 2 ----------
      //  Select selectQty = new Select(qtyDropdown);
        //selectQty.selectByValue("2");   // or selectByVisibleText("2")

        //Thread.sleep(3000);  // let page update

        
        // Click Add to Cart
        WebElement addToCart = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
        addToCart.click();
        Thread.sleep(4000);
    }

    @After
    public void tearDown() throws Exception {
        
        driver.quit();
        Thread.sleep(3000);
    }
}