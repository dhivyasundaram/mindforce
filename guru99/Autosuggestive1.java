package guru99;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestive1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
		Thread.sleep(3000);
	String exptitle= "selenium webdriver";
	List<WebElement> options = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
	for(WebElement eachoptions:options) {
		String acttext= eachoptions.getText();
		if(acttext.equals(exptitle)) {
	eachoptions.click();
	break;
}
////		
////		List<WebElement> options = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
////		for( WebElement eachoptions:options) {
////			String acttitle= eachoptions.getText();
////			if(acttitle.equals(exptitle)) {
////				eachoptions.click();
////				break;
//				
//		//	}
//		//}


	}
	//
	
	}}
