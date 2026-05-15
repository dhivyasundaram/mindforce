package practise;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Checkbox4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//		ChromeDriver driver=new ChromeDriver();	
//		driver.get("https://selenium08.blogspot.com/2019/07/check-box-and-radio-buttons.html");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.manage().window().maximize();	
		// System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
		// Assert.assertFalse(driver.findElement(By.xpath("//input[@value='red']")).isSelected());
		// driver.findElement(By.xpath("//input[@value='red']")).click();
		// Assert.assertTrue(driver.findElement(By.xpath("//input[@value='red']")).isSelected());
		// WebElement blue=driver.findElement(By.xpath("//input[@value='blue']"));
		// blue.click();
		// if(blue.isSelected())
		// {
		// System.out.println("blue checkbox is selected");
		// }
		// else
		// {
		// System.out.println("Something went wrong");
		// }
		// 1) to click all checkbox
//        List<WebElement> checkboxes=  driver.findElements(By.xpath("//input[@type='checkbox'and contains(@name,'color')]"));
//		System.out.println("total no of checkboxes:"+checkboxes.size());
//		Thread.sleep(3000);
		// using for loop
		/*
		 * for(int i=0; i<checkboxes.size();i++) { checkboxes.get(i).click(); }
		 */

		// 2) select mulitple checkbox using choice

		/*
		 * 
		 * for(WebElement chbox: checkboxes) { 
		 * String checkboxname=
		 * chbox.getAttribute("value");
		 *  if(checkboxname.equals("red") ||
		 * checkboxname.equals("orange"))
		 *  { chbox.click(); } }
		 */

		// 3) select last 2 checkboxes
		// total no.of checkboxes- no of checkbox want to select = starting index
		// 6-2=4

		/*
		 * int totalcheckboxes= checkboxes.size();
		 * 
		 * for(int i=totalcheckboxes-2; i<totalcheckboxes;i++) {
		 * checkboxes.get(i).click(); }
		 */

		// 4) select first three checkboxes
//		int totalcheckboxes= checkboxes.size();
//		for(int i=0;i<totalcheckboxes;i++)
//		
//		{
//			if(i<3)
//			{
//				checkboxes.get(i).click();
//			}
//			
//		}

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/07/check-box-and-radio-buttons.html");

		driver.manage().window().maximize();
		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
		
//		Assert.assertFalse(driver.findElement(By.xpath("//input[@value='red']")).isSelected());
//		driver.findElement(By.xpath("//input[@value='red']")).click();
//		Assert.assertTrue(driver.findElement(By.xpath("//input[@value='red']")).isSelected());
//		
		//1) to click all checkbox
     List<WebElement> checkboxes=  driver.findElements(By.xpath("//input[@type='checkbox'and contains(@name,'color')]"));
	System.out.println("total no of checkboxes:"+checkboxes.size());
		Thread.sleep(3000);
		//using for loop
//		
//		  for(int i=0; i<checkboxes.size();i++) { 
//			  checkboxes.get(i).click(); 
//			  }
		//  3) select last 2 checkboxes
			// total no.of checkboxes- no of checkbox want to select = starting index
			// 6-2=4

			
			 int totalcheckboxes= checkboxes.size();
			 
			 for(int i=totalcheckboxes-2; i<totalcheckboxes;i++) {
			 checkboxes.get(i).click(); }
			 
		 
	}
	

}
