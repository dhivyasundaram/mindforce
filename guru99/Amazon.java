package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ChromeDriver driver= new ChromeDriver();
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		//driver.findElement(By.id("twotabsearchtextbox")).sendKeys("MOBILE");
	//	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("MObile");
		//driver.findElement(By.cssSelector("input[id='twotabsearchtextbox']")).sendKeys("tv");
//driver.findElement(By.className("nav-a  ")).click();
	}

}
