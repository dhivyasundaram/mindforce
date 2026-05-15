package webdriver;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class JavaScriptExecutor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(3000);
		js.executeScript("document.querySelector(\".tableFixHead\").scrollTop=5000");
		
List<WebElement> values= driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));//css selector using nth child and classname to select particular row
		int sum=0;
		for (int i=0; i<values.size();i++) // total values in row so values.size
		{
			// System.out.println(Integer.parseInt(values.get(i).getText())); // get text means in string values we cant add two strings
			    
                                                     // so convert string into integer we can use parseint in string format
			sum= sum+Integer.parseInt(values.get(i).getText());
					// 28+0=28
			         // 28+23=51
					
		}
		System.out.println(sum);
		driver.findElement(By.cssSelector(".totalAmount")).getText();
		
		
		// is this in string form
	//driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim();// using breakpoint and debug as java
		                                                                             // trim is to avoid any space
	// convert string into integer
		
		int total = Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
	
		
		// we equals the sum in webpage and total in loading webpage
		Assert.assertEquals(sum,total);
	}
	
}

