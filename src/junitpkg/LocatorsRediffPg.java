package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsRediffPg {
	
	ChromeDriver driver;
	
	@Before
	
	public void setUp() {
	
	driver=new ChromeDriver();
	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");	
	driver.manage().window().maximize();
	}

	@Test
	
	public void LocatorsRdff(){
//		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[2]/input")).sendKeys("Anu");
//		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("ABC");
//		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[4]/input")).click();
//		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[6]/div/input")).sendKeys("1234");
		
		driver.findElement(By.xpath("//input[contains(@name,'name')]")).sendKeys("Anu");// can use input or //*
		driver.findElement(By.xpath("//*[contains(@name,'login')]")).sendKeys("abc");
		driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]")).click();
		
		
	}
}
  
