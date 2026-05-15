package practise;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookietest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Set<Cookie> cookies = driver.manage().getCookies(); // capture all cookies from browser
		System.out.println(cookies.size()); // print size of cookies
		
		
	}

}

