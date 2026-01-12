import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatadrivenTestPg {
	
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
	driver=new ChromeDriver();
	
	}
	@Test
	public void dataDriven() throws IOException {
		driver.get("https://www.facebook.com/");
		FileInputStream fil=new FileInputStream("C:\\Users\\Admin\\Desktop\\Book1.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fil);
		XSSFSheet sht=wb.getSheet("sheet1");
		int rowCnt=sht.getLastRowNum();
		
		
		
		for(int i=1;i<rowCnt;i++)
		{
			String username=sht.getRow(i).getCell(0).getStringCellValue();
			System.out.println("User name : "+username);
			String passWrd=sht.getRow(i).getCell(1).getStringCellValue();
			System.out.println("Password : "+passWrd);

			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(username);
			driver.findElement(By.name("pass")).clear();
			driver.findElement(By.name("pass")).sendKeys(passWrd);
			driver.findElement(By.name("login")).click();
			
		}	
	}

}
