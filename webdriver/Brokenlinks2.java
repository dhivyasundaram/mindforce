package webdriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks2 {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hyrtutorials.com/");
		Thread.sleep(4000);
		List<WebElement> link= driver.findElements(By.tagName("a"));
		System.out.println(link.size());
		for(WebElement links:link) {
			String  linkURL = links.getAttribute("href");
			URL url = new URL(linkURL);
URLConnection openConnection = url.openConnection();
HttpURLConnection httpConnection= (HttpURLConnection) openConnection;
httpConnection.connect();
//if(httpConnection.getResponseCode()==200) {
//	System.out.println(linkURL+"_"+httpConnection.getResponseMessage());
//}
//	else
//	{
//		System.err.println(linkURL+"_"+httpConnection.getResponseCode()+"_"+httpConnection.getResponseMessage());
//	}
if(httpConnection.getResponseCode()>400) {
	System.out.println(linkURL+"_"+httpConnection.getResponseCode()+"_"+httpConnection.getResponseMessage());
}
}

		}
	
	}


