\\\\\\\package guru99;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Autosuggestive {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		FirefoxDriver driver1= new FirefoxDriver();
		driver1.manage().window().maximize();
		driver1.get("https://www.amazon.in/");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
		Thread.sleep(3000);
		//String exptext="selenium tutorial";
		List<WebElement> options = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
		for(WebElement eachoptions:options) {
			System.out.println(eachoptions.getText());
			//String acttext= eachoptions.getText();
			if(eachoptions.getText().equals("selenium interview questions") ){
		eachoptions.click();
		break;
			}
		}
		
		
}

}
