package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Airindia {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.airindia.com/");
		driver.manage().window().maximize();
	//	driver.findElement(By.xpath("//div[@class='d-lg-none py-1 mobile-auto border-bottom-0']")).click();
		//driver.findElement(By.name("name")).click();
		//driver.findElement(By.id("From")).click();
//driver.findElement(By.xpath("//div[@title=\" Ahmedabad, India, IN\"")).click();
         driver.findElement(By.xpath("//input[@id='From']")).click();
}
}