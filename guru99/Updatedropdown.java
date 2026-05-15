package guru99;

import org.openqa.selenium.By;


import org.openqa.selenium.chrome.ChromeDriver;

public class Updatedropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.findElement(By.id("divpaxinfo")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		Thread.sleep(2000L);
		/*int i=1;
	while(i<5)
	{
		driver.findElement(By.id("hrefIncAdt")).click(); // to click 4 times
		i++;
	}
	System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
	
	*/
for( int i=1;i<5;i++)	
{
	driver.findElement(By.id("hrefIncAdt")).click();
}
System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

	driver.findElement(By.id("btnclosepaxoption")).click();
	}
	

}
