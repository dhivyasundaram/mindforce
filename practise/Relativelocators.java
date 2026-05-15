package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class Relativelocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html");
		//syntax
		//driver.findElement(with(By.tagName("xx")).above(webelement));
		
WebElement name= driver.findElement(By.xpath("(//input[@name='name'])[1]"));
System.out.println(driver.findElement(with(By.tagName("label")).above(name)).getText());

//WebElement last= driver.findElement(By.xpath("//label[normalize-space()='Last Name']"));
//driver.findElement(with(By.tagName("input")).below(last)).sendKeys("dhivya");
System.out.println(name.getRect().getDimension().getHeight());
System.out.println( name.getRect().getDimension().getWidth());
	}

}
