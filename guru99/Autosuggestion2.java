package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestion2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.irctc.co.in/");
		driver.manage().window().maximize();
		driver.findElement(By.className("ng-tns-c57-8 ui-autocomplete ui-widget")).sendKeys("chennai");
//WebElement enter= driver.findElement(By.xpath("//input[@class='ng-tns-c57-8 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted']"));
//enter.sendKeys("chennai");
//Thread.sleep(3000);
//enter.sendKeys(Keys.ARROW_DOWN);
//Thread.sleep(3000);
//enter.sendKeys(Keys.ENTER);

	}

}
