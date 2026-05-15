package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox3 {

	public static void main(String[] args) { 
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
		driver.manage().window().maximize();
		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
		//driver.findElement(By.xpath("//*[@value='Manual Tester']")).click();
		
		//if we use this xpath it doesnt click the checkbox because gap between the manual tester
		
	driver.findElement(By.xpath("//input[@value='Manual Tester']")).click();

	}

}
