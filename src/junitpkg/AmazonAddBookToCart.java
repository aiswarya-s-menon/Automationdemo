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
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonAddBookToCart {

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
       // WebElement firstBook = wait.until(
         //       ExpectedConditions.elementToBeClickable(
           //             By.xpath("(//img[@data-image-latency='s-product-image'])[1]")));
     //   firstBook.click();
        
      
        // Click Add to Cart
      driver.findElement(By.xpath("//*[contains(@name,'submit.addToCart')]")).click();
   }

    @After
    public void tearDown() {
        driver.quit();
    }
}
