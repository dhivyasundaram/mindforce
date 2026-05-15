package practise;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Automationpractice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
ChromeDriver driver = new ChromeDriver(options);
     driver.get("https://demoqa.com/automation-practice-form");
     
		options.addArguments("--disable-ads");
		options.addArguments("--disable-extensions");
     driver.manage().window().maximize();
     Thread.sleep(3000);
   
     
	}
	

}
