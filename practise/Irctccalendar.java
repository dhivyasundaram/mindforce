package practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Irctccalendar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector(".ng-tns-c58-10.ui-inputtext.ui-widget.ui-state-default.ui-corner-all.ng-star-inserted")).click();
	List<WebElement> findElements = driver.findElements(By.xpath("//tbody[@class='ng-tns-c58-10']/tr/td"));
	int count= driver.findElements(By.xpath("//tbody[@class='ng-tns-c58-10']/tr/td")).size();
	for(int i=0;i<count;i++) {
		String text = driver.findElements(By.xpath("//tbody[@class='ng-tns-c58-10']/tr/td")).get(i).getText();
		if(text.equalsIgnoreCase("25")) {
			driver.findElements(By.xpath("//tbody[@class='ng-tns-c58-10']/tr/td")).get(i).click();
			break;
	}
	}
//		driver.findElement(By.xpath("//span[@class='allcircle circletwo']")).click();
//		Set<String> Handles = driver.getWindowHandles();
//		Iterator<String> it = Handles.iterator();
//		String parentid= it.next();
//		String childid = it.next();
//		
//		driver.switchTo().window(parentid);
//		//driver.findElement(By.xpath("//a[@title='Bus Tickets']")).click();
//		driver.findElement(By.xpath("//span[@class='allcircle circleone']")).click();
		
		
//		driver.findElement(By.xpath("//span[@class='allcircle circletwo']")).click();
//		Set<String> windowHandles = driver.getWindowHandles();
//		Iterator<String> iterator = windowHandles.iterator();
//		
//		 String parentid= iterator.next();
//		 String childid= iterator.next();
//		 driver.switchTo().window(childid);
//		 JavascriptExecutor js= (JavascriptExecutor)driver;
//			js.executeScript("window.scrollBy(0,500)");
//			Thread.sleep(3000);
//driver.findElement(By.cssSelector("a[title='Tour Packages']")).click();
//		
//		
//		//driver.findElement(By.xpath("//span[@class='allcircle circleone']")).click();
		
		
		
		
		
		
//		driver.findElement(By.xpath("//span[@class='allcircle circletwo']")).click();
//		//Set<String> windowHandles = driver.getWindowHandles();
//		
//		Set<String> windowHandles = driver.getWindowHandles(); //parent,childid
//		
//		 //Iterator<String> iterator = windowHandles.iterator();
//		Iterator<String> iterator = windowHandles.iterator();
//	 String parentid = iterator.next();
//		 String childid = iterator.next();
//		//String next = iterator.next();
//		 //driver.switchTo().window(childid);
//		 driver.switchTo().window(childid);
//		 JavascriptExecutor js= (JavascriptExecutor)driver;
//			js.executeScript("window.scrollBy(0,500)");
//		 Thread.sleep(4000);
//		 	 driver.findElement(By.cssSelector("a[title='Tour Packages']")).click();
//		 
		
		/*
		 * driver.findElement(By.xpath("//span[@class='allcircle circletwo']")).click();
		 * Set<String> windowHandles = driver.getWindowHandles();//parent,child]
		 * 
		 * Iterator<String> iterator = windowHandles.iterator();
		 * 
		 * String parentid = iterator.next(); String childid = iterator.next();
		 * driver.switchTo().window(childid); JavascriptExecutor js =
		 * (JavascriptExecutor ) driver; js.executeScript("window.scrollBy(0,500)");
		 * Thread.sleep(4000); Actions a = new Actions(driver);
		 * 
		 * WebElement move =
		 * driver.findElement(By.cssSelector("a[title='Tour Packages']"));
		 * a.moveToElement(move).build().perform();
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 */
		 	 
		 	 
		 	 
		 	 
		 	 
		 	 
		 	 
		 	 
		
		
	}
}

	
	


