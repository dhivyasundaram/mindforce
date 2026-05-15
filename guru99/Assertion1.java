package guru99;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assertion1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://selenium08.blogspot.com/2019/07/check-box-and-radio-buttons.html");
		driver.manage().window().maximize();
//		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='yellow']")).isSelected());
//		driver.findElement(By.xpath("//input[@value='yellow']")).click();
//		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='yellow']")).isSelected());
		List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type='checkbox' and contains(@name,'color')]"));
		for(int i=0;i<checkbox.size();i++) {
			checkbox.get(i).click();
		}
		
	}
	

}
