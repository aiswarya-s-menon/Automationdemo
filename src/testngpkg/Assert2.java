package testngpkg;

import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assert2 {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void test() {
		WebElement check= driver.findElement(By.xpath("//input[@value='Check availability']"));
		String actual =check.getAttribute("value");
		String expected ="Check availability";
		System.out.println(actual);
		assertEquals(actual, expected);
	}
	@Test
	public void screenshot() throws IOException {
		WebElement check= driver.findElement(By.xpath("//input[@value='Check availability']"));
		File c = check.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("C:\\\\Users\\\\Admin\\\\Desktop\\\\luminar\\\\download5.png"));
	}
	@Test
	public void screen() throws IOException {
		File m = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(m,new File("C:\\\\Users\\\\Admin\\\\Desktop\\\\luminar\\\\download9.png"));
	}
	

}

