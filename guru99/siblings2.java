package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class siblings2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		ChromeDriver driver = new ChromeDriver();
//		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
//		driver.manage().window().maximize();
//		//following siblings
//		//driver.findElement(By.xpath("//label[text()='Email']/following-sibling::input[1]")).sendKeys("abc123@gmail.com");
//
//		driver.findElement(By.xpath("//td[text()='Maria Anders']/preceding-sibling::td/child::input")).click();
//	
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		driver.manage().window().maximize();
		
		//driver.findElement(By.xpath("td[text()='Maria Anders']/preceding-sibling::td/child::input")).click();
		driver.findElement(By.xpath("//td[text()='Maria Anders']/preceding-sibling::td/child::input")).click();
		
	}

}
