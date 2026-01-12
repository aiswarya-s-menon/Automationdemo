package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParaHerbalPg {

    ChromeDriver driver;


    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://rishiherbalindia.linker.store/");
      
    }
    @Parameters({"email", "password"})
    @Test
          public void login(String email, String password) throws Exception {
    	 // WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(30));
    	  driver.findElement(By.xpath("//a[@title='My Account']/span")).click();
    	  Thread.sleep(3000);
    	 
          driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a")).click();
          Thread.sleep(3000);
          
          driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input")).sendKeys(email);
          
          driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input")).sendKeys(password);
          
          driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/button[1]")).click();
       
    }
}
