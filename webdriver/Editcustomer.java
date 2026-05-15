package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Editcustomer {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		// to load an url
		driver.get("https://demo.guru99.com/V4/");
		
		
	//to maximize the window
		driver.manage().window().maximize();
		
// to enter userid
	driver.findElement(By.name("uid")).sendKeys("mngr539483");
	
//to enter password
	driver.findElement(By.name("password")).sendKeys("hEhyjEv");
	
// to click login
	driver.findElement(By.name("btnLogin")).click();
	
	driver.findElement(By.linkText("Edit Customer")).click();
	driver.findElement(By.name("cusid")).sendKeys("55731");
	driver.findElement(By.name("AccSubmit")).click();
	
	}

}
