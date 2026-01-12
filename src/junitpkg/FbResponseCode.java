package junitpkg;


import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FbResponseCode {
	
	ChromeDriver driver;
	
	@Before
	
	public void setUp() {
	 driver=new ChromeDriver();
	 driver.get("https://www.facebook.com");	
	}
	
	@Test
	public void fbResponseCode() throws Exception {
	List<WebElement> li=driver.findElements(By.tagName("a"));
	for(WebElement ele:li)
	{
		String link=ele.getAttribute("href");
		verifyRC(link);// created a method here// u need to mouse over here to get its private void verifyRC
		
	}
	}

	private void verifyRC(String link) throws Exception { 
		
	URI ob=new URI(link);
	
	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	
	int respCode=con.getResponseCode();
	
	if(respCode==200)
	{	
	 System.out.println(link+"------->is a successful link");
	}
	else if(respCode==400)
	{
		System.out.println(link+"---------->is a broken link");
	}
	else
	{
		System.out.println(link+"-------->other links");
	}


}
}
