package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class Dynamicdropdown {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		
		//a[@value='MAA'] xpath for chennai
		//a[@value='BLR'] xpath fo bengaluru
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXTaction")).click();
		
       driver.findElement(By.xpath("//a[@value='BLR']")).click();
       Thread.sleep(2000);
        //driver.findElement(By.xpath("//a[@value='MASFTA'] ")).click();
        //driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();
        
    //parent to child using xpath
        
      driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
     // before clicking on radio button
      
     // System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());
     // driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
      
      // after clicking on radio button
      
   // System.out.println( driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());
    
   
    
    
   // using attribute and assertion
    
    
        System.out.println( driver.findElement(By.id("Div1")).getAttribute("style"));
        
    driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
    
     System.out.println( driver.findElement(By.id("Div1")).getAttribute("style"));
     
      if(driver.findElement(By.id("Div1")).getAttribute("style").contains("1"))
      {
    	  System.out.println("is enabled");
    	  Assert.assertTrue(true);
      }
      else
      {
    	  Assert.assertTrue(false);
      }
      
	}
}



