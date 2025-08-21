package Iframe_more;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_suggestion {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.chromedriver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.navigate().to("https://www.amazon.in/");
		//Thread.sleep(5000);
	//	d.switchTo().frame(1);
		WebElement i=d.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]"));
	//	Thread.sleep(5000);
		i.sendKeys("a");
		//Thread.sleep(3000);
		List<WebElement> autosuggest = d.findElements(By.xpath("//*[@id=\"nav-flyout-searchAjax\"]"));
		Thread.sleep(3000);
		for(WebElement a: autosuggest) {
			System.out.println("result is: "+a.getText());
			Thread.sleep(3000);
		}
		d.close();
		
	}

}
