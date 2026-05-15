package guru99;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandles1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//		ChromeDriver driver=new ChromeDriver();
//		
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		driver.manage().window().maximize();
//		Thread.sleep(3000);
//		JavascriptExecutor js= (JavascriptExecutor)driver;
//		js.executeScript("window.scrollBy(0,1000)");
//	driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
////		//get window handle
//////String windowHandle = driver.getWindowHandle();//C0D0E511E545AC7CFF1C231BA0D40392
//////System.out.println(windowHandle); //43B061D1AF746B5210B2223019CBF874
////		
//		Set<String> windowHandles = driver.getWindowHandles();
//		Iterator<String> it = windowHandles.iterator();
//		String parentid = it.next();
//		String childid = it.next();
//		driver.switchTo().window(childid);
//System.out.println(driver.findElement(By.xpath("//h1[normalize-space()='Peace of mind is just a few clicks away!']")).getText());
//	
//driver.findElement(By.xpath("//h1[normalize-space()='Peace of mind is just a few clicks away!']")).getText();
////driver.findElement(By.xpath(\"//h1[normalize-space()='Peace of mind is just a few clicks away!']\")).getText().split(\"is\")[1].trim();"))
//	Thread.sleep(3000);
//driver.switchTo().window(parentid);
//Thread.sleep(3000);
//	driver.findElement(By.name("username")).sendKeys("Admin");
//	
	
	
	
	
	
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
	driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
	Set<String> windowHandles = driver.getWindowHandles();
	Iterator<String> it = windowHandles.iterator();
	String parentid = it.next();
	String childid = it.next();
	
//	/driver.switchTo().window(childid);
	
//	System.out.println(driver.findElement(By.xpath("//h1[normalize-space()='Peace of mind is just a few clicks away!']")).getText());
//	
//	
//	driver.findElement(By.xpath("//h1[normalize-space()='Peace of mind is just a few clicks away!']")).getText();
//	driver.switchTo().window(parentid);
//	driver.findElement(By.name("username")).sendKeys("Admin");
	}

}
