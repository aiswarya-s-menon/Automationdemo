package testngpkg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class AmazonMobileAddtoCart {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		try {
			if (driver.findElement(By.xpath("//button[text()='Continue shopping']")).isDisplayed()) {
				driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
			}
		}catch(Exception e) {
			System.out.println("no continue shopping");
		}
	}
	@Test
	public void addToCart() throws IOException, InterruptedException {
		WebElement searchbar = driver.findElement(By.xpath("//*[@id='twotabsearchtextbox']"));
		searchbar.sendKeys("Mobile");
		WebElement submit = driver.findElement(By.xpath("//*[@type='submit']"));
		submit.click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,250)");
		Thread.sleep(1000);
		WebElement desiredmobile = driver.findElement(By.partialLinkText("Redmi A4 5G"));
		//desiredmobile.click();
		js.executeScript("arguments[0].scrollIntoView(true);",desiredmobile);
		js.executeScript("arguments[0].click()",desiredmobile);
		Thread.sleep(1000);
		ArrayList<String> list = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(list.get(1));
		js.executeScript("window.scrollBy(0,400)");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3000));
	//	WebElement add = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*input[@value='Add to Cart'])[2]")));
	//	WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));

		// Correct Add to Cart
	//	WebElement addToCart = wait.until(
	//	        ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button"))
	//	);
		
		 Thread.sleep(4000);
		 driver.findElement(By.xpath("//*[contains(@name,'submit.addToCart')]")).click();
		 Thread.sleep(4000);
		

		 //Handle protection popup (optional)
	//	try {
	//	  WebElement noCoverage = wait.until(
		       //   ExpectedConditions.elementToBeClickable(
		          //          By.xpath("//input[@aria-labelledby='attachSiNoCoverage-announce']"))
		  //  );
		  //  noCoverage.click();
	//	} catch (Exception e) {
	//	    System.out.println("No protection popup");
	//	}

		// Go to cart
		Thread.sleep(4000);
		WebElement cart = wait.until(
		        ExpectedConditions.elementToBeClickable(By.id("nav-cart"))
		);
		cart.click();

		// Take screenshot of cart page
		File src = driver.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("C:\\Users\\Admin\\Desktop\\luminar\\download3.png"));
	}
	@AfterTest
	public void close() {
		driver.quit();
	}

}
