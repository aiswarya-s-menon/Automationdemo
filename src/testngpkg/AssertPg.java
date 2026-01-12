package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AssertPg {
	
ChromeDriver driver;
@BeforeTest
public void setUp() {

	driver=new ChromeDriver();
	driver.get("https://www.ebay.com/");
	
}

//@Test // softassertion
//public void titleVerification() {
	//String expTitle="ebay";
	//String actTitle=driver.getTitle();
	//Assert.assertEquals(expTitle, actTitle);
//}
//@Test
//public void logoVerification() {
	
//}
@Test 
public void titleVerification() {
	String expTitle="Electronics, Cars, Fashion, Collectibles & More | eBay";
	String actTitle=driver.getTitle();
	Assert.assertEquals(expTitle, actTitle);
}
@Test
public void logoVerificartion() {
boolean logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]/g/path[2]")).isDisplayed();
Assert.assertTrue(logo);
}

}
