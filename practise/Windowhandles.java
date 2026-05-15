
package practise;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandles {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();			
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		
 driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
 Set<String> windowHandles = driver.getWindowHandles();
 Iterator<String> iterator = windowHandles.iterator();
 String parentid = iterator.next();
 String childid = iterator.next();
 driver.switchTo().window(childid);
 System.out.println(driver.findElement(By.xpath("//h1[normalize-space()='Peace of mind is just a few clicks away!']")).getText());
	//System.out.println(driver.findElement(By.linkText("Peace of mind is just a few clicks away!")).getText());
 driver.findElement(By.xpath("//h1[normalize-space()='Peace of mind is just a few clicks away!']")).getText();

 //driver.findElement(By.name("username")).sendKeys("Admin");
 //String trim = driver.findElement(By.xpath("(//h1[normalize-space()='Peace of mind is just a few clicks away!'])[1]")).getText().split("is")[1].trim();		

 //driver.findElement(By.name("username")).sendKeys(trim);
String peace= driver.findElement(By.xpath("//h1[normalize-space()='Peace of mind is just a few clicks away!']")).getText().split("is")[0];

	
Thread.sleep(3000);
//driver.switchTo().window(parentid);
//
//driver.findElement(By.name("username")).sendKeys(peace);
driver.switchTo().window(parentid);
//WebElement name = driver.findElement(By.name("username"));
//	name.sendKeys(peace);
//	File src = name.getScreenshotAs(OutputType.FILE);
//	FileUtils.copyFile(src,new File("logo1.png"));

WebElement name = driver.findElement(By.name("username"));
name.sendKeys(peace);
File src = name.getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(src, new File("logo3.png"));








	}

}
