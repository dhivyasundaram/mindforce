package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
//testng is one of the testing framework

public class Assertions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		//before clicking it gives false
	//	System.out.println(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		
	Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
			
		// click checkbox
		
		driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
		//after clicking checkbox it gives true
		
		//System.out.println(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		
	Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		
// to find no of checkbox in the url page                         // size is nothing but count of checkbox in page
//		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
//	
//		driver.findElement(By.id("divpaxinfo")).click();
//		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
//		Thread.sleep(2000L);
		/*int i=1;
	while(i<5)
	{
		driver.findElement(By.id("hrefIncAdt")).click(); // to click 4 times
		i++;
	}
	System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
	
	*/
//for( int i=1;i<5;i++)	
//{
//	driver.findElement(By.id("hrefIncAdt")).click();
//	
//}
//
//	driver.findElement(By.id("btnclosepaxoption")).click();
//	Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(),"5 Adult");
//	
//	
//	System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

	
	
	}
	

	
	}


