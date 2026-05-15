package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		WebElement Checkbox1 =driver.findElement(By.id("vfb-6-0"));
		WebElement Checkbox2 =driver.findElement(By.id("vfb-6-1"));
		//checkbox 1 is selected
		Checkbox1.click();
		//System.out.println("checkbox 1 is slected");
		if (Checkbox1.isSelected()) {					
            System.out.println("Checkbox is Toggled On");					

        } else {			
            System.out.println("Checkbox is Toggled Off");					
        }		
		
		
		//Checkbox2.click();
		//System.out.println("Checkbox 2 is selected");
		
		
	}
}
