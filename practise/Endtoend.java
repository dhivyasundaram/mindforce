package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Endtoend {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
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
      // calendar
      driver.findElement(By.cssSelector(".ui-state-default.ui-state-highlight")).click();
      
      //click round checkbox
      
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
      //click senior citizen
		
      		driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
          
      
      //adult clicking
    		driver.findElement(By.id("divpaxinfo")).click();
    		Thread.sleep(2000L);
      
      for( int i=1;i<5;i++)	
      {
      	driver.findElement(By.id("hrefIncAdt")).click();
      
      }
      System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

      	driver.findElement(By.id("btnclosepaxoption")).click();
      	
      	// click currnecy
      	WebElement staticdropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select dropdown = new Select(staticdropdown);
		dropdown.selectByIndex(3);
		
 // CLICK SERACH OPTION USING DIFFERENT LOCATORS
		
		//driver.findElement(By.name("ctl00$mainContent$btn_FindFlights")).click();
		//driver.findElement(By.id("ctl00_mainContent_btn_FindFlights"));
      
	}

}
