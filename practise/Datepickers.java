package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Datepickers {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		String month= "August 2024";
		String date= "14";
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://phptravels.net/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.linkText("Hotels")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='checkin']")).click();	
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("datepicker-days")));
		while(true) 
		{
			String text=driver.findElement(By.xpath("//body/div[10]/div[1]/table[1]/thead[1]/tr[1]/th[@class='switch']")).getText();
			if(text.equals(month))
			{
				break;
			}
			else
			{
				driver.findElement(By.xpath("//body/div[10]/div[1]/table[1]/thead[1]/tr[1]/th[3]")).click();
			}
		}
	
driver.findElement(By.xpath("//body[1]/div[10]/div[1]/table[1]/tbody[1]/tr/td[contains(text(),"+date+")]")).click();
	}

}
