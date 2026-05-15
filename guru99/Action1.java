package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
	Actions a = new Actions(driver);                                                                              // to copy text
	a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("mobile").doubleClick().perform();

	driver.findElement(By.xpath("//div[@id='nav-flyout-searchAjax']/div/div")).click();
	// specific element
	
//	WebElement move= driver.findElement(By.cssSelector("a[id='nav-link-accountList']"));
//	a.moveToElement(move).contextClick().build().perform();
	}

}
