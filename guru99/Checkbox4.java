package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/radio.html");
WebElement Checkbox1=driver.findElement(By.id("vfb-6-0"));
 Checkbox1.click();
 if(Checkbox1.isSelected()) {
	 System.out.println("Checkbox is Toggled on");
 }
 else {
	 System.out.println("Checkbox is Toggled off");
 }
 
	}

}
