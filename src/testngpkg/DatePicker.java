package testngpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePicker {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Datepicker.html");
	driver.manage().window().maximize();
	}
	@Test
	public void datePicktest() 
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//*[@id=\"datepicker1\"]")).click();
		datePickMethod("December 2025","27");
	}
	private void datePickMethod(String expmonth, String expdate) 
	{
     
		while(true)
		{
			String month=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			System.out.println("Month "+month);//june 2025
			if(month.equals(expmonth))
			{
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[1]")).click();// //*[@id=\"ui-datepicker-div\"]/div/a[2](forward arrow)
			}
		    }
		    List<WebElement> dates=driver.findElements(By.xpath("//*[@id='ui-datepicker-div']/table/tbody/tr/td/a"));
		    
		    for(WebElement d:dates) 
		    {	
		    	String datetext=d.getText();// 1 25
		    	if(datetext.equals(expdate))//1=25
		    	{
		    		d.click();
		    		break;
		    	}
		 }	
	}
}
