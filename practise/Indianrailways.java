package practise;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Indianrailways {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		ChromeOptions o = new ChromeOptions();
		o.addArguments("--disable notifications");
		ChromeDriver driver=new ChromeDriver(o);
	
		driver.get("https://www.irctc.co.in/");
		driver.manage().window().maximize();
	

	}

		
	}

