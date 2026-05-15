package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
	driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys(Keys.RETURN);
	//driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys(Keys.ENTER);
	driver.findElement(By.xpath("//h3[normalize-space()='Selenium Testing: Detailed Guide']")).click();
	
	// explicit wait
	

	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[normalize-space()='Selenium Testing: Detailed Guide']")));
//	
//element.click();
	
	
	// another method
	By locator=By.xpath("//h3[normalize-space()='Selenium Testing: Detailed Guide']");
	
	waitForElementPresent(driver,locator,10).click();
	
	
	
	
	}
public static WebElement waitForElementPresent(WebDriver driver,By locator,int timeout) {
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
	wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	return driver.findElement(locator);
	
	
}
}
