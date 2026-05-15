package webdriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		// broken url
		// step- 1 - is to get all urls tied up to the link using selenium
		//some java methods which will call urls and get you the status code 
		// if status code>400  then that the url is not working ---> link tied to url is broken
//a[href*="soapui"]
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	String url=	driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href");
	
	// send the arugument in the url
	
	//to cal openconnection in url so object.method , url.open connection
// this open connection is in written form url connection and casting it
                       //object                     // class.  method
	  HttpURLConnection conn= (HttpURLConnection)new URL(url).openConnection();
	  conn.setRequestMethod("HEAD");
	  conn.connect();
	  int respCode= conn.getResponseCode();
	  System.out.println(respCode);
	  
	   
	   
	   
	   
	   
	   
	}

}
