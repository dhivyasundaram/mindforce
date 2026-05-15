package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Frames1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//ChromeDriver driver=new ChromeDriver();			
//		driver.get("https://jqueryui.com/droppable/");
//		driver.manage().window().maximize();
//		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class=demo-frame]")));
//		Actions a = new Actions(driver);
//		WebElement source = driver.findElement(By.id("draggable"));
//		WebElement target= driver.findElement(By.id("droppable"));
//		a.dragAndDrop(source, target).perform();

//		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
//		driver.manage().window().maximize();
//		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame lazyloaded']")));
//		WebElement item1 = driver.findElement(By.xpath("//li[1]"));
//		WebElement item2 = driver.findElement(By.xpath("//li[2]"));
//		WebElement item3 = driver.findElement(By.xpath("//li[3]"));
//		WebElement item4 = driver.findElement(By.xpath("//li[4]"));
//		
//		WebElement target = driver.findElement(By.xpath("//div[@id='trash']"));
//		Actions a = new Actions(driver);
//		a.dragAndDrop(item1, target).perform();
//		a.dragAndDrop(item2, target).perform();
//		a.dragAndDrop(item3, target).perform();
//		a.dragAndDrop(item4, target).perform();
//	
//		WebElement img1 = driver.findElement(By.xpath("//div[@id='trash']"));
//		WebElement target1=driver.findElement(By.xpath("//ul[@id='gallery']"));
//		a.dragAndDrop(img1, target1).perform();
		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		driver.manage().window().maximize();
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame lazyloaded']")));
		WebElement img4 = driver.findElement(By.xpath("//li[1]"));
	WebElement img2 = driver.findElement(By.xpath("//li[2]"));
		WebElement img3 = driver.findElement(By.xpath("//li[3]"));
		WebElement img1 = driver.findElement(By.xpath("//li[4]"));
		WebElement target = driver.findElement(By.xpath("//div[@id='trash']"));
		Actions a=new Actions(driver);
		a.dragAndDrop(img4, target).perform();
		
		a.dragAndDrop(img2, target).perform();
		
		a.dragAndDrop(img3, target).perform();

		a.dragAndDrop(img1, target).perform();


WebElement img41 = driver.findElement(By.xpath("//div[@id='trash']"));
WebElement target1 = driver.findElement(By.xpath("//ul[@id='gallery']"));
		a.dragAndDrop(img41, target1).perform();
//		 *///WebElement imag1 = driver.findElement(By.xpath("//div[@id='trash']"));
//WebElement target1=driver.findElement(By.xpath("//ul[@id='gallery']"));
//a.dragAndDrop(imag1, target1).perform();
		

	}

}
