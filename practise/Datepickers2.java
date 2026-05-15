package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Datepickers2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
		driver.manage().window().maximize();
driver.findElement(By.id("datepicker")).click();
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
 wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ui-datepicker-div")));
 String amonth = driver.findElement(By.className("ui-datepicker-month")).getText();
 String ayear = driver.findElement(By.className("ui-datepicker-year")).getText();
 while(!(amonth.equals("June") && ayear.equals("2024")))
 {
	 driver.findElement(By.xpath("//a[@data-handler='next']")).click();
	 amonth = driver.findElement(By.className("ui-datepicker-month")).getText();
	 ayear = driver.findElement(By.className("ui-datepicker-year")).getText();
	 
 }
		 driver.findElement(By.xpath("//td[@data-handler='selectDay']/a[text()='11']")).click();
	}

}
