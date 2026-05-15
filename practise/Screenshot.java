
package practise;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//WebDriver
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		 File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		// FileUtils.copyFile(src, new File("C:\\Users\\Lenovo\\screen.png"));
		// FileUtils.copyFile(src, new File(".//screenshot/screen.png"));
		 FileUtils.copyFile(src, new File(".//screenshot/screen.png"));
		//File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 //	FileUtils.copyFile(src, newFile("C:\\Users\\Lenovo\\screen.png"));
	}

}
