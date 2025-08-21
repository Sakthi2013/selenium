package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_Text {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.navigate().to("https://www.tutorialspoint.com/selenium/practice/links.php");
		d.manage().window().maximize();
		Thread.sleep(3000);
		WebElement lk=d.findElement(By.partialLinkText("Ho"));
		Thread.sleep(3000);
		lk.click();
		//Thread.sleep(3000);
		d.close();
		
	}

}
