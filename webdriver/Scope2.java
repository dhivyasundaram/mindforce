package webdriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scope2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		//link count in the page
//		System.out.println(driver.findElements(By.tagName("a")).size());
//		WebElement footerdriver=driver.findElement(By.tagName("footer"));
//		System.out.println(footerdriver.findElements(By.tagName("a")).size());
//		WebElement columndriver = footerdriver.findElement(By.xpath("//div[@class='row justify-content-around pt-4 pb-5 px-5']"));
//		System.out.println(columndriver.findElements(By.tagName("a")).size());
//		//4.click on each link in the column and check if the pages are opening
//				for(int i=0;i<columndriver.findElements(By.tagName("a")).size();i++)
//				{
//					// to select link by using control and enter, using this open link in seperate tab
//					String clickonlink=Keys.chord(Keys.CONTROL,Keys.ENTER);
//					
//					columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);
//					Thread.sleep(5000L);
//				}      // if we didnt close this it shows like staleelement exception in console
//				
//				Set<String>abc =driver.getWindowHandles(); // in this totally we have 4 window
//				Iterator<String> it =abc.iterator();// iterator helps to move one tab to another tab
//				
//				while(it.hasNext())         	// hasnext tells next index will present r not
//					
//				{
//					driver.switchTo().window(it.next());   // where this it.next actually moves to next window
//					
//					System.out.println(driver.getTitle());
//					
//					
//					
//				}
//				
				System.out.println(driver.findElements(By.tagName("a")).size());
				WebElement footerdriver = driver.findElement(By.tagName("footer"));
				System.out.println(footerdriver.findElements(By.tagName("a")).size());
				WebElement columndriver = footerdriver.findElement(By.xpath("//div[@class='row justify-content-around pt-4 pb-5 px-5']"));
	System.out.println(columndriver.findElements(By.tagName("a")).size());
	for(int i=0;i<columndriver.findElements(By.tagName("a")).size();i++)
	{
		String chord = Keys.chord(Keys.CONTROL,Keys.ENTER);
		columndriver.findElements(By.tagName("a")).get(i).sendKeys(chord);
		Thread.sleep(3000);
	}
	Set<String> windowHandles = driver.getWindowHandles();
	
	Iterator<String> iterator = windowHandles.iterator();
	while(iterator.hasNext()) {
		driver.switchTo().window(iterator.next());
		System.out.println(driver.getTitle());
	}
	
	
	
	}

}
