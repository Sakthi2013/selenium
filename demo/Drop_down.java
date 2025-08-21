package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop_down {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.navigate().to("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
		WebElement dd=d.findElement(By.xpath("//*[@id=\"post-2646\"]/div[2]/div/div/div/p/select"));
		Select s=new Select(dd);
		s.selectByIndex(56);
		Thread.sleep(4000);
	//	d.close();
		s.selectByVisibleText("Anguilla");
		Thread.sleep(4000);
		s.selectByValue("ASM");
		Thread.sleep(4000);
		d.close();

	}

}
