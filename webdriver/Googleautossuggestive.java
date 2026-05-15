package webdriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Googleautossuggestive {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
		Thread.sleep(3000);
		
		String exptitle= "selenium tutorial";
		
	
	List<WebElement> options = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
	//	List<WebElement> options = driver.findElements(By.xpath("(//div[@class='UUbT9 EyBRub'])[1]/div"));	
	for(WebElement eachoptions:options) {
		String acttext= eachoptions.getText();
		if(acttext.equals(exptitle)) {
			eachoptions.click();
			break;
		}
		
		
	}

	}

}
