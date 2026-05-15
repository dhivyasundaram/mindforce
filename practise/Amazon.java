package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//		ChromeDriver driver=new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("bags");
//		driver.findElement(By.id("nav-search-submit-button")).click();
//		Thread.sleep(2000L);
//		driver.findElement(By.xpath("(//i[@class='a-icon a-icon-checkbox'])[1]")).click();
//		Thread.sleep(2000);
//		
//		driver.findElement(By.xpath("(//span[contains(text(),'Laptop Backpacks')])[1]")).click();
//		//driver.findElement(By.xpath("(//span[contains(text(),'See more')])[1]")).click();
//		//driver.findElement(By.linkText("See more")).click();
//		Thread.sleep(3000);
		 
ChromeDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		WebElement goo = driver.findElement(By.id("APjFqb"));
		goo.sendKeys("Amazon");
		goo.sendKeys(Keys.ENTER);
		driver.findElement(By.xpath("//span[@class='VuuXrf']")).click();  //Normal Xpath
		WebElement sea = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		
		sea.sendKeys("m");
		Thread.sleep(1000);
		sea.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		sea.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		sea.sendKeys(Keys.ENTER);
		driver.findElement(By.xpath("(//i[@class='a-icon a-icon-star-medium a-star-medium-4'])[2]")).click();
	}

}
