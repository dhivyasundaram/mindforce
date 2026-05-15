package webdriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestive3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
driver.findElement(By.cssSelector(".gLFyf")).sendKeys("selenium");
Thread.sleep(3000);
//String exptitle="selenium tutorial";
List<WebElement> options = driver.findElements(By.xpath("(//ul[@class='G43f7e'])[1]/li"));
//for(WebElement eachoptions:options) {
//	if (eachoptions.getText().equals("selenium interview questions")) {
//		eachoptions.click();
//		break;
//	}
//}
//for(WebElement eachoptions:options) {
//	String acttitle= eachoptions.getText();
//	if(acttitle.equals(exptitle)){
//		eachoptions.click();
//		break;
//	}
//}
for(WebElement eachoptions:options) {
	if(eachoptions.getText().equals("selenium interview questions")) {
		eachoptions.click();
		break;
	}
}

	}

}
