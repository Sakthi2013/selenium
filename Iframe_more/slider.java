package Iframe_more;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class slider {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.navigate().to("https://practice.expandtesting.com/horizontal-slider");
		WebElement sl=d.findElement(By.xpath("//*[@id=\"core\"]/div/div/div/input"));
		Thread.sleep(2500);
		for(int i=0;i<=5;i++) {
			sl.sendKeys(Keys.ARROW_RIGHT);
		}
		Thread.sleep(2500);
		for(int i=5;i>=2;i--)
		{ 
			sl.sendKeys(Keys.ARROW_LEFT);
		}
		}
	}


