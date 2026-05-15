package webdriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rahulshetty {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		// to give implicit wait -- to handle the no such element exception
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().window().maximize();
        driver.findElement(By.id("inputUsername")).sendKeys("rahul");
        driver.findElement(By.name("inputPassword")).sendKeys("hello123");
        driver.findElement(By.className("signInBtn")).click();
       System.out.println( driver.findElement(By.cssSelector("p.error")).getText());
       driver.findElement(By.linkText("Forgot your password?")).click();
       
       //Thread.sleep(2000); to overcome error in console for elementclickintercepted exception
       
       driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
       
    // by css selector
       
       driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("john84@gmail.com");
       //to clear,to use different locators
       
       driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
       //use different locators type=text use rare conditions only,always use prefered locators
       
     driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("john86@gmail.com");
     
    driver.findElement(By.xpath("//form/input[3]")).sendKeys("7856987520");
    
    driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
    
    System.out.println(driver.findElement(By.cssSelector("form p")).getText());
    
    driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
    
    Thread.sleep(2000);
    
    driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
    
    driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
    
    
    driver.findElement(By.id("chkboxOne")).click();
    
    driver.findElement(By.xpath("//button[contains(@class,'submit ')]")).click();
   
    
    
	}

}
