package webdriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();	
		// 1.get the count of links in the page
		//a
		System.out.println(driver.findElements(By.tagName("a")).size());
		
	
		//2.get the link in footer section section only,so create webelement and create mini driver
		
		WebElement footerdriver= driver.findElement(By.id("gf-BIG"));
		
		 // count of footer section, instead of driver we use footer driver, this is limiting webdriver	
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		
		//3.column in footer section
		
		WebElement columndriver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(columndriver.findElements(By.tagName("a")).size());
		
		//4.click on each link in the column and check if the pages are opening
		for(int i=1;i<columndriver.findElements(By.tagName("a")).size();i++)
		{
			// to select link by using control and enter, using this open link in seperate tab
			String clickonlink=Keys.chord(Keys.CONTROL,Keys.ENTER);
			
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);
			Thread.sleep(5000L);
		}      // if we didnt close this it shows like staleelement exception in console
		
			Set<String>abc =driver.getWindowHandles(); // in this totally we have 4 window
			Iterator<String> it =abc.iterator();// iterator helps to move one tab to another tab
			
		while(it.hasNext())         	// hasnext tells next index will present r not
			
		{
			driver.switchTo().window(it.next());   // where this it.next actually moves to next window
			
			System.out.println(driver.getTitle());
			
			
			
		}
		
		
		
		
		
		
		}
	}
		

	


