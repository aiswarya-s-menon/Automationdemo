package testngpkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ContextNDblclick {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
    @Test
    public void rightNdbleClick(){
    WebElement rightclickbtn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
    WebElement dblclickBtn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
    WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]"));// there is no poblem without storing u can simly write as drv.findelemt.click() so it will click its options
    Actions act=new Actions(driver);
    act.contextClick(rightclickbtn).perform();
    edit.click();
    driver.switchTo().alert().accept();
    act.doubleClick(dblclickBtn).perform();
    Alert a=driver.switchTo().alert();
    String alertText=a.getText();
    System.out.println(alertText);
    
    
    }
}
