package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Checkbox3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/selenium_automation_practice.htm");
//		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
//		Assert.assertFalse(driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).isSelected());
//		driver.findElements(By.xpath("//input[@type='checkbox']"));
		
		
		

  System.out.println( driver.findElements(By.xpath("//input[@type='checkbox']")).size());
  int size = driver.findElements(By.xpath("//input[@type='checkbox']")).size();
  driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();

	}

}
