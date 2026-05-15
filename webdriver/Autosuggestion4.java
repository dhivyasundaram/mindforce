
package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Autosuggestion4 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//ChromeDriver driver=new ChromeDriver();
//		
//		driver.get("https://www.amazon.in/");
//		driver.manage().window().maximize();
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//div[@id='nav-flyout-searchAjax']/div/div")).click();

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("Gopis1004");	
		driver.findElement(By.name("password")).sendKeys("Apjkalam1!");
		driver.findElement(By.xpath("//input[@value='Log In']")).click();
//		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(src,new File("C:\\Users\\Lenovo\\screnshot2.png"));
		driver.findElement(By.linkText("Open New Account")).click();
		WebElement dropdown1 = driver.findElement(By.id("type"));
		Select dropdown=new Select (dropdown1);
		dropdown.selectByVisibleText("SAVINGS");
		WebElement dropdown2 = driver.findElement(By.id("fromAccountId"));
		Select dropdown3=new Select (dropdown2);
		dropdown3.selectByVisibleText("17451");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.findElement(By.linkText("Transfer Funds")).click();
		driver.findElement(By.id("amount")).sendKeys("10000");
		WebElement dropdown4 =driver.findElement(By.id("fromAccountId"));
		Select dropdown5=new Select (dropdown4);
		dropdown5.selectByValue("18117");
		WebElement dropdown6 = driver.findElement(By.id("toAccountId"));
		Select dropdown7=new Select (dropdown6);
		dropdown7.selectByVisibleText("18339");

	


	}

}
