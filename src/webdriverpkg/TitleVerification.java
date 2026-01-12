package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
		
		ChromeDriver driver= new ChromeDriver();// created obj
		
		driver.get("https://www.google.com/");// loaded url
		
		driver.manage().window().maximize();// to maximize the window
		
		String expTitle="Google";
		
		String actualTitle=driver.getTitle();// to get title of any webpage because we are expecting as GOOGLE in case we dont know title we use driver.getTitle()
		
		System.out.println(actualTitle);
		
		if(expTitle.equals(actualTitle))// used to compare expected and actual, if we expect as GOOGLE we use expTitle.equalsIgnorecase otherwise it will become error
		{
			System.out.println("Pass");// we used here is validation
		}
		else
		{
			System.out.println("Fail");
		}
	}

}
