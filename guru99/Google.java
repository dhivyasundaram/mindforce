package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.co.in/");
		driver.manage().window().maximize();
		// driver.findElement(By.xpath("//div[@class='RNNXgb']/div/div[2]/textarea")).sendKeys("amazon");

		driver.findElement(By.xpath("//div[@class='RNNXgb']/div/div[2]/textarea[@class='gLFyf']")).sendKeys("amazon");

	}

}
