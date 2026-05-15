package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hotelapplogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// To open a chrome browser
	ChromeDriver driver=new ChromeDriver();
				// to load an url
	driver.get("https://demo.guru99.com/V4/");
				
			//to maximize the window
	driver.manage().window().maximize();
	
		// to enter userid
	driver.findElement(By.name("uid")).sendKeys("mngr502580");
			
	//to enter password
	driver.findElement(By.name("password")).sendKeys("asehEhU");

   // to click login
		driver.findElement(By.name("btnLogin")).click();
		// to verify the title
		String exp_title="Guru99 Bank Manager HomePage";
		
		
		String act_title=driver.getTitle();
		
		if(exp_title.equals(act_title)==true)
		{
			System.out.println("test is passed");
		}
		else
		{
		System.out.println("test is failed");
		}
			
	}
}
