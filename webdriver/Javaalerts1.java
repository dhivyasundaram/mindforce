package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javaalerts1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/delete_customer.php");
		driver.manage().window().maximize();
//		driver.findElement(By.name("cusid")).sendKeys("53460");
//		driver.findElement(By.xpath("//input[@name='submit']")).click();
//		Thread.sleep(3000);
//		System.out.println(driver.switchTo().alert().getText());
//		//driver.switchTo().alert().accept();
//		driver.switchTo().alert().dismiss();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		driver.findElement(By.name("cusid")).sendKeys("53460");
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
		//driver.switchTo().alert().accept();
		//driver.switchTo().alert().dismiss();
		System.out.println(driver.switchTo().alert().getText());
		

	}

}
