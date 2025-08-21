package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Name_field {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		Thread.sleep(2500);
		d.findElement(By.className("form-control")).sendKeys("it's me...");
		Thread.sleep(2500);
		d.findElement(By.id("email")).sendKeys("work-agutha@aguthu.com");
		Thread.sleep(2500);
		d.findElement(By.xpath("//*[@id=\"address\"]")).sendKeys("mudinja kandupudi #420 street");
		Thread.sleep(2500);
		d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("ithuthan");
		Thread.sleep(2500);
		d.close();
		
		

	}

}
