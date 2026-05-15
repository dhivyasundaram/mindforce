

package webdriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		// to count the frames in that website
//		System.out.println(driver.findElements(By.tagName("iframe")).size());
//		// switch using arg
//	//	driver.switchTo().frame(0);
//		
//		
//		
//		// switch using webelement
driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));
////		
////		
//		
//driver.findElement(By.id("draggable")).click();
//		
//		
	//drag and drop concept
//		Actions a = new Actions(driver);
//		WebElement source=driver.findElement(By.id("draggable"));
//		WebElement target=driver.findElement(By.id("droppable"));
//	a.dragAndDrop(source, target).build().perform();
////	
//	// come back out of the frames we use 
//	
//	driver.switchTo().defaultContent();
//	

	
	Actions a = new Actions (driver);
	WebElement source = driver.findElement(By.xpath("//div[@id='draggable']"));
	WebElement target = driver.findElement(By.xpath("//div[@id='droppable']"));
	a.dragAndDrop(source, target).perform();
	
	
	
	
	
	
	
	
		
		
		
		
	}

}
