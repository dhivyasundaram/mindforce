package webdriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Limitingwebdriver {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footerdriver = driver.findElement(By.tagName("footer"));
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
WebElement columndriver = footerdriver.findElement(By.xpath("//div[@class='row justify-content-around pt-4 pb-5 px-5']"));
	System.out.println(columndriver.findElements(By.tagName("a")).size());
	for(int i=0; i<columndriver.findElements(By.tagName("a")).size();i++)
	{
		String click = Keys.chord(Keys.CONTROL,Keys.ENTER);
		columndriver.findElements(By.tagName("a")).get(i).sendKeys(click);
		Thread.sleep(4000);
	}
		Set<String> windowHandles = driver.getWindowHandles();
		 Iterator<String> iterator = windowHandles.iterator();
		 while(iterator.hasNext()) //hasnext tells next window will present r not
		 {
			 driver.switchTo().window(iterator.next());
			 System.out.println(driver.getTitle());
		 }
	}
	}


