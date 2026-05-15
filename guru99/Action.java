package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
//		driver.get("https://www.amazon.in/");
//driver.manage().window().maximize();
//     Actions a = new Actions(driver);
//     
//     a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("mobile").doubleClick().perform();
//	driver.findElement(By.xpath("//input[@type='submit']")).click();
	}
	
	

}
