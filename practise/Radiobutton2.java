package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Radiobutton2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/08/radio-buttons.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();	
		WebElement green= driver.findElement(By.xpath("//input[@name='green']"));
		green.click();
		System.out.println("green is successfully selected");
		// in one single step
		//driver.findElement(By.xpath("//input[@name='green']")).click();
		
		
		WebElement yellow= driver.findElement(By.xpath("//input[@name='yellow']"));
		
		yellow.click();
		System.out.println("yellow is successfully selected");
		
	}

}
