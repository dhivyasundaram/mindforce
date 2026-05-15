package webdriver;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class Deletecookies2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
//		driver.get("https://tutorialsninja.com/demo/");
//		driver.manage().deleteAllCookies();

		driver.get("https://www.google.com/");
//		driver.manage().deleteCookieNamed("NID");
//		Set<Cookie> cookies = driver.manage().getCookies();
//		for(Cookie cookie:cookies) {
//			System.out.println(cookie);
//		driver.manage().deleteCookieNamed("NID");
//		Set<Cookie> cookies = driver.manage().getCookies();
//		for(Cookie cookie:cookies) {
//			System.out.println(cookie);
//		}
		driver.manage().deleteCookieNamed("NID");
		Set<Cookie> cookies = driver.manage().getCookies();
		for(Cookie cookie:cookies) {
			System.out.println(cookie);
		}
//		driver.manage().addCookie(new Cookie("FOO", "BAR"));
//		Cookie cookieNamed = driver.manage().getCookieNamed("FOO");
//		System.out.println(cookieNamed );
		
		
		
		
		// ADD A NEW COOKIE INTO BROWSER
		driver.manage().addCookie(new Cookie ("FOO","BAR"));
		Cookie cookieNamed = driver.manage().getCookieNamed("FOO");
		System.out.println(cookieNamed);
		
		//DELETE THAT ADDED COOKIES
		driver.manage().deleteCookieNamed("FOO");
		Set<Cookie> cookies1 = driver.manage().getCookies();
		for(Cookie cookie1:cookies1) {
			System.out.println(cookie1);
		}
		
		
	
	}

}
