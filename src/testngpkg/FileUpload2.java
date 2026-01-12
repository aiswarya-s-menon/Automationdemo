package testngpkg;


import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload2 {
	
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver(); 	
		}
    @Test
    public void roboPg() throws Exception {
        driver.get("https://demo.guru99.com/test/upload/");
      //  driver.manage().window().maximize();
      
        
       driver.findElement(By.name("uploadfile_0")).click();
       Thread.sleep(3000);
       
       fileUpload("C:\\Users\\Admin\\Desktop\\Demo1.docx");
     
       
       driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("submitbutton")).click();
    }

    
	private void fileUpload(String filepath) throws AWTException {
	StringSelection str=new StringSelection(filepath);
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
	
	Robot robo=new Robot();
	robo.keyPress(KeyEvent.VK_CONTROL);
	robo.keyPress(KeyEvent.VK_V);
	robo.keyRelease(KeyEvent.VK_V);
	robo.keyRelease(KeyEvent.VK_CONTROL);
	
	robo.delay(2000);
	robo.keyPress(KeyEvent.VK_ENTER);
	robo.keyRelease(KeyEvent.VK_ENTER);
	robo.delay(2000);
		
	}
}
