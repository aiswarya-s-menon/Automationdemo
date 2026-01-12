package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPg {
	
ChromeDriver driver;
@Before
public void setUp() {
driver=new ChromeDriver();
driver.get("file:///C:/Users/Admin/Desktop/alert.html");
}
@Test
public void alertHadling() throws Exception {
WebElement displayButton=driver.findElement(By.xpath("/html/body/input[1]"));
displayButton.click();
Thread.sleep(3000);
Alert a=driver.switchTo().alert();
String alertText=a.getText();
System.out.println(alertText);
a.accept(); // there is accept() and dismiss() methods
WebElement FirstName=driver.findElement(By.xpath("/html/body/input[2]"));
FirstName.sendKeys("Aiswarya");
WebElement LastName=driver.findElement(By.xpath("/html/body/input[3]"));
LastName.sendKeys("s Menon");
}
}
