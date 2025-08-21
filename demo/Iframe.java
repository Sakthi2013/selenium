package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

public class Iframe {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.get("https://demo.automationtesting.in/Frames.html");
		d.manage().window().maximize();
	//	Thread.sleep(3000);
		d.switchTo().frame(1);
		WebElement i=d.findElement(By.xpath("/html/body/section/div/div/div/input"));
		//Thread.sleep(3000);
		i.sendKeys("hello");
		//Thread.sleep(3000);
		d.switchTo().parentFrame();
		//Thread.sleep(3000);
		WebElement si=d.findElement(By.xpath("/html/body/section/div[1]/div/div/div/div[1]/div/ul/li[2]/a"));
		si.click();
		d.switchTo().frame(2);
		d.switchTo().frame(0);
	WebElement w=d.findElement(By.xpath("/html/body/section/div/div/div/input"));
	w.sendKeys("check");
		}

}
