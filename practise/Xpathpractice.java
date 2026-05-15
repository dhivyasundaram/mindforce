package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathpractice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page");
	driver.manage().window().maximize();
		//driver.findElement(By.xpath("//input[@type='email']")).sendKeys("dhivya");
		driver.findElement(By.cssSelector("input[id='userId']")).sendKeys("dhivya");
		Thread.sleep(2000);
		driver.findElement(By.name("Password")).sendKeys("abcd");
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.manage().window().maximize();
		
		
	
		

		

	}

}
