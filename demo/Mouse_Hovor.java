package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_Hovor {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.navigate().to("https://webflow.com/made-in-webflow/mouse-hover");
		d.manage().window().maximize();
		Thread.sleep(2500);
		WebElement mh1=d.findElement(By.xpath("//*[@id=\"__next\"]/div/div/main/div/div[2]/div[2]/div[1]/div[2]/div[1]/a/div[2]/div[2]/div"));
		Thread.sleep(2500);
		WebElement mh2=d.findElement(By.xpath("//*[@id=\"__next\"]/div/div/main/div/div[2]/div[2]/div[1]/div[2]/div[3]/a/div[2]/div[2]/div"));
		Thread.sleep(2500);
		WebElement mh3=d.findElement(By.xpath("//*[@id=\"__next\"]/div/div/main/div/div[2]/div[2]/div[1]/div[2]/div[6]/a/div[2]/div[2]/div"));
		Thread.sleep(2500);
		Actions a=new Actions(d);
		a.moveToElement(mh3).perform();
		Thread.sleep(2500);
		a.moveToElement(mh2).perform();
		Thread.sleep(2500);
		a.moveToElement(mh1).perform();
		Thread.sleep(2500);
		mh1.click();
		Thread.sleep(2500);
		d.close();

	}

}
