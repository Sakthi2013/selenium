package Iframe_more;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Css_selector {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.get("https://www.practicesoftwaretesting.com/");
		d.manage().window().maximize();
	//	d.switchTo().frame(0);
		d.findElement(By.cssSelector("input#search-query")).sendKeys("spanner");
		Thread.sleep(2500);
		d.findElement(By.xpath("//*[@id=\"filters\"]/form[2]/div/button[2]")).click();
		Thread.sleep(2500);
		d.close();

	}

}
