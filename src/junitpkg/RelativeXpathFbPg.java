package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathFbPg {
	
	ChromeDriver driver;
	
	@Before
	
	public void setUp() {
		
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	}
	
	@Test
	 public void RelativeXpath() {
		
	// Relative xpath = //tagname[@attributename='attribute value']
		
//	driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abc@yopmail.com");
//	driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("abc@123");
//	driver.findElement(By.xpath("//button[@name='login']")).click();
	
	// if we are using CONTAINS we can give as- driver.findElement(By.xpath("//*[contains@name,'email')]")).sendKeys("abc@yopmail.com"); 
	
driver.findElement(By.xpath("//*[contains(@name,'email')]")).sendKeys("abc@yopmail.com");
driver.findElement(By.xpath("//*[contains(@name,'pass')]")).sendKeys("abc@123");
driver.findElement(By.xpath("//*[contains(@type,'submit')]")).click();


//we use this to store
//WebElement userName=driver.findElement(By.xpath("//*[contains(@name,'email')]"));// here there is no action that is send keys
//userName.sendKeys("abc@yopmail.com"); here it will do action


  
	}
}
