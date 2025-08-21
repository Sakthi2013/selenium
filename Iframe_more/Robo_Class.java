package Iframe_more;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Robo_Class {

	public static void main(String[] args) throws InterruptedException, AWTException {
		System.setProperty("webdriver.chrome.chromedriver","C:\\Chrome Path\\chromedriver.exe");
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.practicesoftwaretesting.com/");
			WebElement ds=driver.findElement(By.xpath("//*[@id=\"Layer_1\"]"));
			Actions a=new Actions(driver);
			a.contextClick(ds).perform();
			Thread.sleep(3000);
			Robot r=new Robot();
			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);
		    r.keyPress(KeyEvent.VK_DOWN);
		    r.keyRelease(KeyEvent.VK_DOWN);
		    r.keyPress(KeyEvent.VK_DOWN);
		    r.keyRelease(KeyEvent.VK_DOWN);
		    Thread.sleep(3000);
		    r.keyPress(KeyEvent.VK_ENTER);
		    r.keyRelease(KeyEvent.VK_ENTER);
		    Thread.sleep(3000);
		    driver.close();
		
		
	}

}
