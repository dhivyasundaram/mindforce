package guru99;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Siblings1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
	//	EdgeDriver driver= new EdgeDriver();
		driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html#");
		driver.manage().window().maximize();
		// following siblings
    // driver.findElement(By.xpath("//label[text()='Email']/following-sibling::input[1]")).sendKeys("hyr123@gmail.com");
     
     // parent axes method
   //label[text()='Email']/following-sibling::input[1]/parent::div
     
     
     //child method
     
   //div[@class='container']/child::input[@type='text']
        
     
     // preceding sibling
   //td[text()='Maria Anders']/preceding-sibling::td/child::input
		
	//	driver.findElement(By.xpath(" //td[text()='Maria Anders']/preceding-sibling::td/child::input")).click();
		driver.findElement(By.xpath("//td[text()='Maria Anders']/preceding-sibling::td/child::input]")).click();
     
     // descendant method grandchild
     
   //div[@class='container']/descendant::button
     
     
     //ancestor grandparent
     
   //div[@class='buttons']/ancestor::div
		
		
		
	//	driver.findElement(By.xpath("//label[text()='Email']/following-sibling::input[1]")).sendKeys("abc12@gmail.com");
		
		
		
		
		
		
		
		
		
		
		
		//td[text()='Maria Anders']/preceding-sibling::td/input[@type='checkbox']
		
		
		
	}

}
