package testngpkg;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScreenshotPg {

	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
	driver=new ChromeDriver();
	driver.get("file:///C:/Users/Admin/Desktop/alert.html");
	}
	@Test
	public void screenShot() throws IOException {
	  
	       File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	       org.openqa.selenium.io.FileHandler.copy(c, new File("C:\\Users\\Admin\\Desktop\\SOFTWARE TESTING\\screenShotPg.png"));
		   WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
		   File buttonImg=button.getScreenshotAs(OutputType.FILE);
		   org.openqa.selenium.io.FileHandler.copy(buttonImg,new File("./screenshots/buttonImg.png"));
	}
}
