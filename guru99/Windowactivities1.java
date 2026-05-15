package guru99;



import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowactivities1 {

	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub

//driver.navigate().to("https://www.amazon.in/");
//driver.navigate().back();
//Thread.sleep(3000);
//driver.navigate().forward();















		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");



      driver.navigate().to("https://www.amazon.in/");
      driver.navigate().back();
      Thread.sleep(3000);
      driver.navigate().forward();









	}

}
