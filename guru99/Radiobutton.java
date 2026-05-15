package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobutton {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		WebElement radio1 = driver.findElement(By.id("vfb-7-1"));
		WebElement radio2 =driver.findElement(By.id("vfb-7-2"));
		WebElement radio3 = driver.findElement(By.id("vfb-7-3"));
		//radio button 1 is selected
		radio1.click();
		//System.out.println("radio button option 1 is selected");
       //radio button1 is deselected and radio button 2 is selected
		radio2.click();
		System.out.println("radio button option 2 is selected");
	//radio button 2 is deselected and radio button3 is selected
		radio3.click();
		System.out.println("radio butto option 3 is selected");
	}

}
