package webdriver;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

public class Deletecookies {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
//		ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		// driver.manage().deleteAllCookies();
//		driver.get("https://google.com/");
//
//		// casting our driver object to takescreen shot by using this getscreenshotas
//		// getscreenshot is only visible when casting our driver object into
//		// TAKESCREENSHOT method
//		// get the output as file format, that storing in source file called src
//
//		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//
//
//		// method to copy the file from the source object to local machine
//		FileUtils.copyFile(src, new File("c:\\Users\\Lenovo\\screenshot1.png"));
		
		
		
		
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://google.com/");
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	//	FileUtils.copyFile(src,new File("C:\\Users\\Lenovo\\screnshot2.png"));
		
		FileUtils.copyFile(src,new File(".//screenshot/screen.png"));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
