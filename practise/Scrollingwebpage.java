
package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import webdriver.JavaScriptExecutor;

public class Scrollingwebpage {
	public static void main(String[] args) throws InterruptedException {
		
		
//		  ChromeDriver driver = new ChromeDriver();
//		  driver.get("https://the-internet.herokuapp.com/");
//		  driver.manage().window().maximize(); 
//		  Thread.sleep(4000);
//		  
//		  JavascriptExecutor js = (JavascriptExecutor)driver;
//		  js.executeScript("window.scrollBy(0,400)");
//		  Thread.sleep(4000);
//		  js.executeScript("window.scrollBy(0,-200)");
		  
		  
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		  driver.manage().window().maximize();
		  Thread.sleep(4000);
		  JavascriptExecutor js = (JavascriptExecutor)driver;
		  // scrolling by pixel
		//  js.executeScript("window.scrollBy(0,500)");
		  
		  // scroll utill find element
		  
//		WebElement flag = driver.findElement(By.xpath("//div[@id='content']/div[2]/div[2]/table/tbody/tr[19]"));
//		js.executeScript("arguments[0].scrollIntoView();",flag); //“arguments[0]” means first index of page starting at 0.
		  
		  
		  //scroll page till bottom
		  
		  js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		  
		
	}

}

