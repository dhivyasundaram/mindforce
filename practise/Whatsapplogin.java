package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Whatsapplogin {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://whatsapp.webjaadu.com/login");
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("xoom.finserve@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Yennaapp4*");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(5000);
		//driver.findElement(By.xpath("//div[@class='sidebar-nav sidebar-nav-one d-flex flex-column flex-column-fluid w-100 pt-lg-0 hide-x-scroll']/ul/li[4]")).click();
//driver.findElement(By.xpath("//a[@class='btn btn-light btn-active-light-primary m-r-1 border-end']")).click();
	driver.findElement(By.xpath("//span[text()='WA Contact']")).click();
//driver.findElement(By.xpath("//span[text()='WA Contact']")).click();
	Thread.sleep(3000);
	Actions a = new Actions(driver);
	WebElement move = driver.findElement(By.xpath("//div[@class='card b-r-10']/div/div[2]/a/i[@class='position-absolute l-11 fs-14 fal fa-edit']"));
	a.moveToElement(move).build().perform();
}
}
