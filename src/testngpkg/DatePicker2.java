package testngpkg;

import java.io.File;
import java.io.IOException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePicker2 {
	EdgeDriver driver;
	@BeforeTest
	public void setUp() {
		driver = new EdgeDriver();
		driver.get("https://www.trivago.in/en-IN?themeId=280&sem_keyword=trivago&sem_creativeid=72636953390707&sem_matchtype=be&sem_network=o&sem_device=c&sem_campaignid=191340818&sem_adgroupid=3930406455&sem_targetid=40966707859&cipc=br&cip=9119110005&msclkid=f9fcc7e0b0a31a0e65a2aefdee05bd4c");
		driver.manage().window().maximize();
	}
	@Test
	public void test() throws IOException, InterruptedException {
		WebElement date = driver.findElement(By.xpath("//*[text()='Select dates']"));
		date.click();
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,200)");
		Thread.sleep(4000);
		fromDatepick("October 2026","15");
		Thread.sleep(4000);
		toDatepick("November 2026","21");
		Thread.sleep(4000);
		WebElement ele = driver.findElement(By.xpath("//*[@data-testid='search-form-calendar']"));
		File pic = ele.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(pic,new File("C:\\Users\\Admin\\Desktop\\luminar\\download5.png"));
	}
	public void toDatepick(String expmonth, String expdate) {
		WebElement actmonth = driver.findElement(By.xpath("//*[@class='fgDTEh']/h3"));
		String actualmonth = actmonth.getText();
		if(expmonth.equalsIgnoreCase(actualmonth)) {
			List <WebElement> todate = driver.findElements(By.xpath("//*[@class='q0nnsl OJ6CdL']/button"));
			for(WebElement date:todate) {
				String todatepick = date.getText();
				if(todatepick.equals(expdate)) {
					date.click();
					break;
			}
		}
	}	
	}
	public void fromDatepick(String frommnth, String date) {
		while(true) {
			WebElement frommon = driver.findElement(By.xpath("//*[@class='uxgGry']/h3"));
			String actmonth = frommon.getText();
			if (frommnth.equalsIgnoreCase(actmonth))
			{
				break;
			}else {
				WebElement nextbutton = driver.findElement(By.xpath("//*[@data-testid='calendar-button-next']"));
				nextbutton.click();
			}
		}
		List <WebElement> dates = driver.findElements(By.xpath("//*[@class='q0nnsl Y8J1zk']/button"));
		for(WebElement d:dates) {
			String actdate = d.getText();
			if(date.equals(actdate)) {
				d.click();
				break;
			}
		}	
	}
	@AfterTest
	public void tearDown() {
		driver.close();
	}
}
