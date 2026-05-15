
package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;





public class Dropdown {

	public static void main(String[] args) {
		//// TODO Auto-generated method stub
		//System.setProperty("Webdriver.chrome.driver","C:\\Program Files\\Google\\Chrome\\Application\\chromedriver_win32\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.manage().window().maximize();
		driver.findElement(By.name("firstName")).sendKeys("dhivya");
		driver.findElement(By.name("lastName")).sendKeys("S");
		driver.findElement(By.name("phone")).sendKeys("9900449923");
		driver.findElement(By.id("userName")).sendKeys("dhivya98@gmail.com");
		driver.findElement(By.name("address1")).sendKeys("Sri Kousiga plaza Selaiyur");
		driver.findElement(By.name("city")).sendKeys("Chennai");
		driver.findElement(By.name("state")).sendKeys("Tamillnadu");
		driver.findElement(By.name("postalCode")).sendKeys("600100");
//	Select dropcountry=new Select(driver.findElement(By.name("country")));
//	
//	
//	
//	
//	
//	
//	
//	
//	// dropcountry.selectByVisibleText("ARGENTINA");
//	// System.out.println(dropcountry.getFirstSelectedOption().getText());
//	//dropcountry.selectByValue("ALBANIA");
//	// System.out.println(dropcountry.getFirstSelectedOption().getText());
//	dropcountry.selectByIndex(10);
//	 System.out.println(dropcountry.getFirstSelectedOption().getText());
		
		
//		Select dropcountry = new Select (driver.findElement(By.name("country")));
//		//dropcountry.selectByIndex(2);
//		//dropcountry.selectByVisibleText("ARGENTINA");
//		dropcountry.selectByValue("INDIA");
//		
////	System.out.println(dropcountry.getFirstSelectedOption().getText());
//		Select objSelect = new Select(driver.findElement(By.name("country"))) ;
//		objSelect.selectByIndex(0);
//		//System.out.println(objSelect);
//		driver.findElement(By.name("country"));
//		
//		Select dropcountry= new Select(driver.findElement(By.name("country")));
//		
//		//dropcountry.selectByIndex(0);
//		//dropcountry.selectByValue("ANTARCTICA");
//		dropcountry.selectByVisibleText("AMERICAN SAMOA");
//		
//		System.out.println(dropcountry.getFirstSelectedOption().getText());
//		
//		
		
		
		
		
		
		
		
		driver.findElement(By.name("country")).click();
		Select dropcountry= new Select(driver.findElement(By.name("country")));
		//dropcountry.selectByIndex(5);
		//dropcountry.selectByValue("ALBANIA");
		dropcountry.selectByVisibleText("AMERICAN SAMOA");
		
		
		System.out.println(dropcountry.getFirstSelectedOption().getText());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	

	
	}


}
