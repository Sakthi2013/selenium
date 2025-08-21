package demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pop_alert {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.navigate().to("https://vinothqaacademy.com/alert-and-popup/");
		Thread.sleep(2000);
		WebElement a1=d.findElement(By.xpath("//*[@id=\"main\"]/div[2]/div[1]/div/section[3]/div/div[1]/div/div/div/center/button"));
		a1.click();
		Alert a=d.switchTo().alert();
		Thread.sleep(2000);
		System.out.println("Alert message is:"+a.getText());
		a.dismiss();
		WebElement a2=d.findElement(By.xpath("//*[@id=\"main\"]/div[2]/div[1]/div/section[3]/div/div[3]/div/div/div/center/button"));
		a2.click();
		Alert aa=d.switchTo().alert();
		Thread.sleep(5000);
		aa.sendKeys("Y");
		Thread.sleep(3000);
		d.close();
		
		
		

	}

}
