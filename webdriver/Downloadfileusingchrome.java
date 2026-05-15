package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Downloadfileusingchrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/FileDownload.html");
		// for text format file
		driver.findElement(By.xpath("//textarea[@id='textbox']")).sendKeys("Framework");
		// to generate button
		driver.findElement(By.xpath("//button[@id='createTxt']")).click();
		// to click download link
		driver.findElement(By.id("link-to-download")).click();
		
		
		
// for pdf download file
		driver.findElement(By.id("pdfbox")).sendKeys("pdfdownload");
		driver.findElement(By.cssSelector("button[id='createPdf']")).click();
		driver.findElement(By.id("pdf-link-to-download")).click();
		
		
		
		
	}

}
