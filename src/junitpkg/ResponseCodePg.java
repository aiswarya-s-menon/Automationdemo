package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import org.junit.Test;

public class ResponseCodePg {

 String link="https://www.facebook.com";

 @Test
 public void responseCode() throws Exception {
	
	URI ob=new URI(link); // its a parameterized constructor so we passing link this is to open the connection// mouse over for throws excepton
	
	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();//type casting// open connection method is not available in URI class so it is available in its sub class HttpURLConnection 
	
	int responseCode=con.getResponseCode();// because our value is integer// because link is get here and its stored
	
	System.out.println(responseCode);
	
	if(responseCode==200)
	{
		System.out.println(link+"--------------> is a successful link");
	}
	else if(responseCode==404)
	{
		System.out.println("Broken link");
	}
	else
	{
		System.out.println("Other links");
	}
}	
	
}  // type casting
   // float f=0.5;
   // double d=(double)f;
