package demo;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_and_Drop {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.get("https://demo.automationtesting.in/Static.html");
		d.manage().window().maximize();
		WebElement dr=d.findElement(By.id("angular"));
		WebElement dp=d.findElement(By.id("droparea"));
		WebElement dr1=d.findElement(By.id("mongo"));
		WebElement dp1=d.findElement(By.id("droparea"));
		WebElement dr2=d.findElement(By.id("node"));
		WebElement dp2=d.findElement(By.id("droparea"));
				
		Actions add=new Actions(d);
		Thread.sleep(3000);
		add.dragAndDrop(dr, dp).build().perform();
		add.dragAndDrop(dr1, dp1).build().perform();
		add.dragAndDrop(dr2, dp2).build().perform();
		Thread.sleep(3000);
		d.close();
	}
	

}
