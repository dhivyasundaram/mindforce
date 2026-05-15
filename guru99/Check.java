package guru99;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Check {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Gopinath");
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Subramanian");
		
		driver.findElement(By.xpath("//input[@name='sex'][1]")).click();
		List<WebElement> Experience = driver.findElements(By.xpath("//input[@name='exp'and contains(@value, '7')]"));

	}

}
