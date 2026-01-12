package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FbParaPg {
	
	ChromeDriver driver;
	
	@BeforeTest
	
	public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	}
   
	@Parameters({"usrname", "psswd"})
	@Test
	public void loginPg(String usrname, String psswd) {
	    driver.findElement(By.name("email")).sendKeys(usrname);
	    driver.findElement(By.name("pass")).sendKeys(psswd);
	    driver.findElement(By.name("login")).click();
	}

}
