package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Button_check {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver wd=new ChromeDriver();
//			wd.navigate().to("https://www.tutorialspoint.com/selenium/practice/check-box.php");
//		Thread.sleep(3000);
//		WebElement cb1=wd.findElement(By.xpath("//*[@id=\"bs_1\"]/span[1]"));
//		cb1.click();
//		Thread.sleep(3000); 
//		WebElement cb2=wd.findElement(By.xpath("//*[@id=\"bf_1\"]/span[1]"));
//		cb2.click();
//		Thread.sleep(3000);
//		WebElement cb3=wd.findElement(By.xpath("//*[@id=\"c_io_2\"]"));
//		cb3.click();
//		Thread.sleep(3000);
		
		wd.navigate().to("https://formstone.it/components/checkbox/");
		WebElement cb1=wd.findElement(By.xpath("//*[@id=\"example-0\"]/div/div[1]/form/fieldset[4]/div/div/div"));
		cb1.click();
		Thread.sleep(3000);
		WebElement cb2=wd.findElement(By.xpath("//*[@id=\"example-0\"]/div/div[1]/form/fieldset[2]/div/div/div"));
		cb2.click();
		Thread.sleep(3000);
		WebElement cb3=wd.findElement(By.xpath("//*[@id=\"page\"]/div/div/div[2]/div/a"));
		cb3.click();
	//	WebElement cb4=wd.findElement(By.xpath("//*[@id=\"example-1\"]/div/div[1]/form/fieldset/div/div/span[2]"));
	//	cb3.click();

	}

}
