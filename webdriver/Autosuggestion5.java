package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestion5 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
ChromeDriver driver=new ChromeDriver();
		
//		driver.get("https://www.irctc.co.in/");
//		driver.manage().window().maximize();
//WebElement enter= driver.findElement(By.xpath("//input[@class='ng-tns-c57-8 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted']"));
//	
//	enter.sendKeys("chennai");
//	Thread.sleep(3000);
//	enter.sendKeys(Keys.ARROW_DOWN);
//	Thread.sleep(3000);
//	enter.sendKeys(Keys.ARROW_DOWN);
//	Thread.sleep(3000);
//	enter.sendKeys(Keys.ENTER);
//
//driver.get("https://www.google.com/");
//WebElement enter = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
//enter.sendKeys("amazon");
//Thread.sleep(3000);
//enter.sendKeys(Keys.ARROW_DOWN);
//Thread.sleep(3000);
//enter.sendKeys(Keys.ARROW_DOWN);
//Thread.sleep(3000);
//enter.sendKeys(Keys.ENTER);
ChromeDriver mmm=new ChromeDriver();
mmm.manage().window().maximize();
mmm.get("https://www.irctc.co.in/");
WebElement ss= mmm.findElement(By.cssSelector(".ng-tns-c57-8.ui-inputtext.ui-widget.ui-state-default.ui-corner-all.ui-autocomplete-input.ng-star-inserted"));

// class=
//WebElement enter= mmm.findElement(By.xpath("//input[@class='ng-tns-c57-8 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted']"));
ss.sendKeys("chennai");
	
	}

}
