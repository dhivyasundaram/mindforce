package guru99;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assertionyahoo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String exptitle = "Yahoo";
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://login.yahoo.com/");
		driver.manage().window().maximize();
		String acttitle = driver.getTitle();
		System.out.println("The title of the application is:" + acttitle);
		// Assert.assertEquals(acttitle, exptitle);
		//Assert.assertEquals(acttitle, exptitle);
		

		Thread.sleep(3000);
		driver.close();
	}

}
