package webdriver;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

public class Debugging {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		// System.setProperty("Webdriver.chrome.driver","C:\\Users\\Lenovo\\Downloads\\chromedriver_win32");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("abc");
		int a = 5;
		getScreenshot(driver);

		
	}

	public static void getScreenshot(ChromeDriver driver) throws IOException {
		driver.get("https://google.com/");
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		// method to copy the file from the source object to local machine
		FileUtils.copyFile(src, new File("c:\\Users\\Lenovo\\screenshot1.png"));
	}
}
