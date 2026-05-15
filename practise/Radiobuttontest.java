package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobuttontest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/08/radio-buttons.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		//Locate the radio button "Green". 
	     WebElement green = driver.findElement(By.xpath("//input[@name='green']")); 

	// Verify that radio button "Green" is enabled and visible. 
	     if(green.isEnabled() && green.isDisplayed()) 
	     { 
	 // Using System.out.println method, we will display a message that will indicate whether the verification was successful or not. 
	        System.out.println("Radio button is enabled and visible"); 
	 } 
	else { 
	    System.out.println("Radio button is disabled and invisible"); 
	 } 
	// Verify that radio button is not selected before clicking on it. 
	     if(!green.isSelected()) 
	     { 
	        green.click(); 
	// Verify that "Green" option has been selected. 
	     if(green.isSelected()) 
	     { 
	// Use System.out.println method to display a message that will indicate whether verification is successful or not and the "Green" option has been selected or not. 
	         System.out.println("'Green' option is selected"); 
	   } 
	 else { 
	      System.out.println("Something is wrong, 'Green' option is not selected"); 
	   } 
	 } 

	}

}
