package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class KlProperty {
	
	ChromeDriver driver;
	@Before
	
	public void setUp() {
		
	driver=new ChromeDriver();
	driver.get("https://keralaproperty.in/");
	}

	@Test
	
	public void Klproperty() throws Exception {
	driver.findElement(By.xpath("/html/body/header/div[1]/div/a[1]")).click();
	driver.findElement(By.xpath("//*[@id=\"ulogin\"]")).sendKeys("abc@yopmail.com");
	driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("abc@1234");
	driver.findElement(By.xpath("/html/body/header/div[1]/div/a[1]")).click();
	driver.findElement(By.xpath("//*[contains(@id='sub_logbtn')]")).click();
	
	Thread.sleep(4000);
	String url=driver.getCurrentUrl();
	String loginurl="https://keralaproperty.in/member/myhome/";
	if(url.equals(loginurl))
	{
		System.out.println("Successfully logged in");
	}
	else
	{
		System.out.println("Error");
	}
	System.out.println("Page title: "+driver.getTitle());
	WebElement logo=driver.findElement(By.xpath("/html/body/header/div[2]/div/a[1]/img"));
	if(logo.isDisplayed())
	{
		System.out.println("logo is displayed");
	}
	else
	{
		System.out.println("logo is not present");
	}
	
	WebElement drop=driver.findElement(By.xpath("//a[@class=\"dropdown-toggle\"]"));
	Select ob=new Select(drop);
	ob.deselectByVisibleText("Ernakulam");
	driver.findElement(By.xpath("//a[@class='dropdown-toggle']")).click();
	driver.findElement(By.xpath("//a[text()='Ernakulam']")).click();
	}
	
}
