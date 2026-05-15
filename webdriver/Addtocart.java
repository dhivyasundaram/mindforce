package webdriver;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Addtocart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		// excepted array to enter multiple products
		String[] itemsNeeded = {"cucumber","Brocolli"};
		
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();
		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		for(int i=0; i<products.size();i++)
		{     
			//brocolli-1kg
			
			
			// why get i means it calculate from the 0th index,when i=0
			String[] name=products.get(i).getText().split("-");
			String formattedName= name[0].trim(); // trim usage means to avoid space in name either left r right
			
			//convert array into array list for easy search
			// CHECK WHETHER NAME YOU EXTRACTED IS PRESENT IN ARRAY OR NOT
			List itemsneededlist  = Arrays.asList(itemsNeeded);
			
			//only for one item select cucumber
			//if(name.contains("cucumber"))
			int j=0;
			if( itemsneededlist.contains(formattedName))
				
		
			{
				j++;
				// click on add to cart
				
		//driver.findElement(By.xpath("//button[contains(text(),'ADD TO CART')]")).click();
		driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
		//break; use break statement only for one item selected
		// if multiple item selected means do not use break statement because it cannot click another item
		
				
			}
		} 
		

	}

}
