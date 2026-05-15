package guru99;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calendar3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

//		ChromeDriver driver=new ChromeDriver();
//		driver.get("https://www.path2usa.com/travel-companion/");
//		
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//	js.executeScript("window.scrollBy(0,1000)");
//	Thread.sleep(3000);
//        driver.findElement(By.xpath("//input[@id='form-field-travel_comp_date']")).click();
//        // to click the date contains all  date as common
//        // common attribute and put in to the list
//        
//		List<WebElement>dates= driver.findElements(By.cssSelector(".flatpickr-day"));
//	//	no.of dates in that month
//		 int count= driver.findElements(By.cssSelector(".flatpickr-day")).size();
//		 
//		 for(int i=0;i<count;i++)
//		 {
//			String text= driver.findElements(By.cssSelector(".flatpickr-day")).get(i).getText();
//			// excepted date is present means equals the date
//			if(text.equalsIgnoreCase("23"))
//			{        // then go and click the date
//				driver.findElements(By.cssSelector(".flatpickr-day")).get(i).click();
//				//after clicking
//				break;
//			}
//		 }
//		
	ChromeDriver driver =new ChromeDriver();
	driver.get("https://www.path2usa.com/travel-companion/");
	driver.manage().window().maximize();
	JavascriptExecutor js= (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,1000)");
	Thread.sleep(3000);
	driver.findElement(By.id("form-field-travel_comp_date")).click();
	while(!driver.findElement(By.xpath("//div[@class='flatpickr-calendar animate arrowTop open']/div[1]")).getText().contains("april"));
	{
		driver.findElement(By.xpath("//span[@class='flatpickr-next-month']")).click();
	}
	List<WebElement> Calender = driver.findElements(By.cssSelector(".flatpickr-day"));
	int count =driver.findElements(By.cssSelector(".flatpickr-day")).size();
	for (int i=0;i<count;i++)
	{
		String text=driver.findElements(By.cssSelector(".flatpickr-day")).get(i).getText();
		if (text.equalsIgnoreCase("26")) {
			
	
			driver.findElements(By.cssSelector(".flatpickr-day")).get(i).click();
		break;
		}
		
	}
//	ChromeDriver driver =new ChromeDriver();
//	driver.get("https://www.path2usa.com/travel-companion/");
//	driver.manage().window().maximize();
//	JavascriptExecutor js= (JavascriptExecutor)driver;
//	js.executeScript("window.scrollBy(0,1000)");
//	driver.findElement(By.xpath("//input[@id='form-field-travel_comp_date']")).click();
//	List<WebElement> Calender = driver.findElements(By.cssSelector(".flatpickr-day"));
//	int size = driver.findElements(By.cssSelector(".flatpickr-day")).size();
//	for(int i=0;i<size;i++) {
//		String text = driver.findElements(By.cssSelector(".flatpickr-day")).get(i).getText();
//		if(text.equalsIgnoreCase("26")) {
//			driver.findElements(By.cssSelector(".flatpickr-day")).get(i).click();
//			break;
//		}
//	}
//		

		
		
		
	}

}
		
		
	
