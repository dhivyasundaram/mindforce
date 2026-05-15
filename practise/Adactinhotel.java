package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Adactinhotel {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("dhivya0796");
//		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("9DVE4Q");
//		driver.findElement(By.id("login")).click();
//		
//		WebElement staticdropdown1 = driver.findElement(By.id("location"));
//		Select  dropdown = new Select (staticdropdown1);
//		dropdown.selectByIndex(3);
//		Thread.sleep(2000);
//		System.out.println(dropdown.getFirstSelectedOption().getText());
		                // dropdown.selectByVisibleText("London");
	                    // System.out.println(dropdown.getFirstSelectedOption().getText());
	                    // dropdown.selectByValue("Sydney");
		                 // System.out.println(dropdown.getFirstSelectedOption().getText());
//	driver.findElement(By.id("hotels")).click();
//		
//		
//	driver.findElement(By.xpath("//option[@value='Hotel Creek']")).click();
//	Thread.sleep(3000);
//	driver.findElement(By.id("room_type")).click();
//	driver.findElement(By.xpath("//option[@value='Double']")).click();
//	driver.findElement(By.name("room_nos")).click();
//	driver.findElement(By.xpath("(//option[@value='3'])[1]")).click();
//	driver.findElement(By.id("datepick_in")).sendKeys("08/08/2023");
//	driver.findElement(By.name("datepick_out")).sendKeys("09/08/2023");
//	driver.findElement(By.name("adult_room")).click();
driver.findElement(By.name("username")).sendKeys("dhivya0796");
		driver.findElement(By.name("password")).sendKeys("41P641");
		driver.findElement(By.name("login")).click();
		WebElement dropdown1 =driver.findElement(By.id("location"));
		Select dropdown=new Select(dropdown1);
		dropdown.selectByVisibleText("Adelaide");
		WebElement dropdown2 =driver.findElement(By.id("hotels"));
		Select dropdown3=new Select(dropdown2);
		dropdown3.selectByIndex(1);
		WebElement dropdown5= driver.findElement(By.id("room_type"));
		Select dropdown4=new Select(dropdown5);
		dropdown4.selectByVisibleText("Super Deluxe");
		WebElement dropdown6= driver.findElement(By.id("room_nos"));
		Select dropdown7=new Select(dropdown6);
		dropdown7.selectByVisibleText("2 - Two");
		driver.findElement(By.name("datepick_in")).sendKeys("25/12/2023");
		driver.findElement(By.name("datepick_out")).sendKeys("27/12/2023");
		WebElement dropdown8=driver.findElement(By.id("adult_room"));
		Select dropdown9=new Select (dropdown8);
		dropdown9.selectByVisibleText("2 - Two");
		WebElement dropdown10=driver.findElement(By.id("child_room"));
		Select dropdown11=new Select(dropdown10);
		dropdown11.selectByVisibleText("2 - Two");
//	
		
	}

}
