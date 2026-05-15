package webdriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestive {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.findElement(By.id("autosuggest")).sendKeys("ar");
		Thread.sleep(3000);
		List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		
		//for(WebElement option:options)
		{
			//if(option.getText().equalsIgnoreCase("India"))
			{
				
				//option.click();
				//break;  // once will click india option statement will break
			}
			

			for(WebElement eachoption:options)
			{
				if(eachoption.getText().equalsIgnoreCase("Argentina"))
				{
					
					eachoption.click();
					break;  // once will click argentina option statment will break
				}
				
			
		}
		
		}
	
	}
}
	

