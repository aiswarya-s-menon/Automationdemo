package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsFbPg {
		
		

		ChromeDriver driver;
		
		
		@Before
		public void setUp(){
		
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
			
			
		}
		@Test
		public void LocatorsPg() {
			driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[1]/input")).sendKeys("abc@yopmail.com");//inspect on the field to check its id or name(it should not be dynamic)
			driver.findElement(By.id("pass")).sendKeys("abc@123");
			driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[2]/button")).click();// because it is button so click
			
		

		} // By.id("email") id is fixed not dynamic while inspecting email field it is now changed to By.xpath

}

