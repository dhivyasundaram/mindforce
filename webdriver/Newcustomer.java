package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Newcustomer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// To open a chrome browser
		ChromeDriver driver=new ChromeDriver();
		// to load an url
		driver.get("https://demo.guru99.com/V4/");
		
	//to maximize the window
		driver.manage().window().maximize();
		
		
// to enter userid
	driver.findElement(By.name("uid")).sendKeys("mngr559501");
	
//to enter password
	driver.findElement(By.name("password")).sendKeys("pujYzUj");
	
// to click login
	driver.findElement(By.name("btnLogin")).click();

//to click new customer
	driver.findElement(By.linkText("New Customer")).click();
	

//TO Enter customer name
	driver.findElement(By.name("name")).sendKeys("arun");
	
	// to click gender
	driver.findElement(By.name("rad1")).click();
	
	
	driver.findElement(By.id("dob")).sendKeys("04071996");
	
	
	//to enter address
	driver.findElement(By.name("addr")).sendKeys("Sri Koushigan plaza Selaiyur");
	
	driver.findElement(By.name("city")).sendKeys("Chennai");
	
	driver.findElement(By.name("state")).sendKeys("Tamilnadu");
	
	driver.findElement(By.name("pinno")).sendKeys("600100");
	
	driver.findElement(By.name("telephoneno")).sendKeys("9499009923");
	
    driver.findElement(By.name("emailid")).sendKeys("mngr52558102@gmail.com");
	
	driver.findElement(By.name("password")).sendKeys("hEhyjEv");
	
	driver.findElement(By.name("sub")).click();
	
	
	
	
	
	


	
	

	}

}
