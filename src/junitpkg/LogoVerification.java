package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoVerification {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
	@Test
	public void LogoVerify() {
	WebElement logo=driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));		
	
	
	if(logo.isDisplayed())
	{
	  System.out.println("Logo is Present");
	}
	
	else
	{
		System.out.println("Logo is not present");
	}

}
   }

