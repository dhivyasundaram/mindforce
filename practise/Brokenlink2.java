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

public class Brokenlink2 {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/newtours/");
		Thread.sleep(4000);
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		for(int i=0;i<links.size();i++) {
			WebElement ele = links.get(i);
			String url = ele.getAttribute("href");
			URL link = new URL(url);
	
			//URLConnection openConnection = link.openConnection();
			HttpURLConnection httpURLconnection= (HttpURLConnection) link.openConnection();
			Thread.sleep(4000);
			int responseCode = httpURLconnection.getResponseCode();
			if(responseCode>400) {
				System.out.println(url+"-"+ "is brokenlink");
			}
			else {
				System.out.println(url+"-"+ "is validlink");
			}
		}

	}

}
