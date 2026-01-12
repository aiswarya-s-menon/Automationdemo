package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;



public class LoginKlProperty2 {
	
	ChromeDriver driver;
	
	@Before
	public void setup() {
	driver=new ChromeDriver();
	driver.get("https://keralaproperty.in/member/login/");
	driver.manage().window().maximize();
	
	}
	
	
	@Test
	public void loginklproperty() {
	driver.findElement(By.name("ulogin")).sendKeys("abc@gmail.com");	
	driver.findElement(By.name("upass")).sendKeys("ABC@12");	
	driver.findElement(By.id("sub_logbtn")).click();
		
}
	@After
	public void teardown() {
		driver.close();
	}
	
		
}
	
	
	
	
	
	
	


