package practise;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
//		ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.hyrtutorials.com/");
//	 List<WebElement> link = driver.findElements(By.tagName("a"));
//	 System.out.println(link.size());
//	 for(WebElement links:link) 
//	 {
//		 String linkURL = links.getAttribute("href");
//		 
//		 URL url = new URL(linkURL); // CREATE A URL INSTANCE
//		 URLConnection openConnection = url.openConnection();
//		 HttpURLConnection httpURLconnection = (HttpURLConnection) openConnection;
//		 httpURLconnection .connect();
//		 if( httpURLconnection.getResponseCode()==200) {
//			 System.out.println(linkURL+ "_" + httpURLconnection.getResponseCode()+"_"+httpURLconnection.getResponseMessage());
//		 }
//		 
//		 
//		 
//		}
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hyrtutorials.com/");
		Thread.sleep(4000);
		List<WebElement> link = driver.findElements(By.tagName("a"));
		System.out.println(link.size());
		
		for(WebElement links:link) {
			String linkURL= links.getAttribute("href");
			URL url = new URL (linkURL);
			URLConnection openConnection = url.openConnection();
			HttpURLConnection httpURLconnection= (HttpURLConnection) openConnection;
		
			httpURLconnection.connect();
			
			  if(httpURLconnection.getResponseCode()==200) { System.out.println(linkURL+"_"
			  +httpURLconnection.getResponseMessage()); } else {
			  System.err.println(linkURL+"_"+httpURLconnection.getResponseCode()+"_"
			  +httpURLconnection.getResponseMessage()); }
//			 
//			if( httpURLconnection.getResponseCode()>400) {
//				
//				System.err.println(linkURL+"_"+httpURLconnection.getResponseCode()+"_"
//						  +httpURLconnection.getResponseMessage()); 
				}
			}
		}
			
 

	
	
	
	


