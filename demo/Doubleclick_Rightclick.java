package demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick_Rightclick {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.navigate().to("https://vinothqaacademy.com/mouse-event/");
		Thread.sleep(5000);
		WebElement dc=d.findElement(By.id("dblclick"));
		Thread.sleep(2000);
		Actions ac=new Actions(d);
		Thread.sleep(3000);
		ac.doubleClick(dc).perform();
		Thread.sleep(2000);
		WebElement rc=d.findElement(By.id("rightclick"));
		Thread.sleep(2000);
		ac.contextClick(rc).perform();
		Thread.sleep(2000);
		d.findElement(By.xpath("//*[@id=\"myDiv\"]/ul/center[2]/a")).click();
		Thread.sleep(2000);
		WebElement dc1=d.findElement(By.xpath("//*[@id=\"main\"]/div[2]/div[1]/div/section[3]/div/div[1]/div/div/div/center/button"));
		dc1.click();
		Thread.sleep(2000);
		Alert a1=d.switchTo().alert();
		System.out.println(a1.getText());
		a1.accept();
//		d.close();
		
	}

}
