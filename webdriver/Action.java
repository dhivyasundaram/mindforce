package webdriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		Actions a = new Actions(driver);
//		
//		// to enter hello in search box in captial letter
//                                                                                                        // double click to select the text
//		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().perform();
//		//move to specific element               
//		WebElement move= driver.findElement(By.cssSelector("a[id='nav-link-accountList']"));
//	a.moveToElement(move).contextClick().build().perform();
////	
//		driver.get("https://www.ebay.com/");
//		//WebElement findElement = driver.findElement(By.xpath("//ul[@class='hl-cat-nav__container']/li[3]/a"));
//		WebElement findElement = driver.findElement(By.xpath("//ul[@class='hl-cat-nav__container']/li/a[contains(.,'Electronics')]"));
//		Actions a = new Actions(driver);
//		//a.moveToElement(findElement).contextClick().build().perform();
//		a.moveToElement(findElement).perform();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		Actions a = new Actions(driver);
//		//a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().perform();
//		WebElement move = driver.findElement(By.xpath("//a[@id='nav-link-accountList']"));
//		a.moveToElement(move).contextClick().build().perform();
		
//		driver.get("https://www.ebay.com/");
//		driver.manage().window().maximize();
//		Actions a = new Actions(driver);
//		WebElement move= driver.findElement(By.xpath("//ul[@class='hl-cat-nav__container']/li[3]/a"));
//		a.moveToElement(move).perform();
		//a.moveToElement(move).contextClick().build().perform();
		
		
		
		//ul[@class='hl-cat-nav__container']/li/a[contains(.,'Electronics')]
		
		
		
		  driver.get("https://www.irctc.co.in/nget/train-search");
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		  driver.findElement(By.cssSelector(
		  ".ng-tns-c57-8.ui-inputtext.ui-widget.ui-state-default.ui-corner-all.ui-autocomplete-input.ng-star-inserted"
		  )).sendKeys("MS"); driver.findElement(By.cssSelector(
		  ".ng-tns-c57-9.ui-inputtext.ui-widget.ui-state-default.ui-corner-all.ui-autocomplete-input.ng-star-inserted"
		  )).sendKeys("RMM"); driver.findElement(By.
		  xpath("//input[@class='ng-tns-c58-10 ui-inputtext ui-widget ui-state-default ui-corner-all ng-star-inserted']"
		  )).click(); List<WebElement> findElements =
		  driver.findElements(By.xpath("//tbody[@class='ng-tns-c58-10']/tr/td")); int
		  count =
		  driver.findElements(By.xpath("//tbody[@class='ng-tns-c58-10']/tr/td")).size()
		  ;
		                                                                                                                                                                               
		for (int i=0; i< count; i++) 
		{
			String text = driver.findElements(By.xpath("//tbody[@class='ng-tns-c58-10']/tr/td")).get(i).getText();
			if (text.equalsIgnoreCase("25")) {
			
				driver.findElements(By.xpath("//tbody[@class='ng-tns-c58-10']/tr/td")).get(i).click();
				break;
			}
			
			
	}


		
		
		
		
	}
}