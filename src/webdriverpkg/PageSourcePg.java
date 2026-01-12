package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class PageSourcePg {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		
        driver.get("https://www.google.com/");
        
        driver.manage().window().maximize();
        
        String pageSrc=driver.getPageSource();// by using this we are able to identify the all contents in the page
        
        System.out.println(pageSrc);// it will print all contents in the console
		
        if(pageSrc.contains("Gmail"))// we use contains keyword to check present or not it is a string value
        {
        	System.out.println("Text present");
        }
        else
        {
        	System.out.println("Text missing");
        }
		
		
		
		

	}

}
