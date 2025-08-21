package Iframe_more;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tool_tip {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.get("https://www.globalsqa.com/demo-site/tooltip/#Forms%20Based");
		WebElement i=d.findElement(By.xpath("//*[@id=\"Forms Based\"]"));
		i.click();
		WebElement sc = d.findElement(By.xpath("//*[@id=\"post-2679\"]/div[2]/div/div/div[3]/p/iframe"));
        Thread.sleep(2500);
	    d.switchTo().frame(sc);
		Thread.sleep(2000);
	    WebElement fn=d.findElement(By.xpath("//*[@id=\"firstname\"]"));//=sc.gettagname("iframe");
		Thread.sleep(2000);
		//fn.click();
		System.out.println(fn.getText());
		fn.sendKeys("hello");
	//	System.out.println(fn.getText());
////		d.findElement(By.xpath("//*[@id=\"firstname\"]")).sendKeys("hello");
////       d.get("https://www.globalsqa.com/demoSite/practice/tooltip/forms.html");
//		WebElement i=d.findElement(By.xpath("//*[@id=\"firstname\"]"));
//		Thread.sleep(6000);
//		i.sendKeys("hello");
//		
//		d.get("https://jqueryui.com/tooltip/");
//		d.switchTo().frame(0);
//		d.findElement(By.id("age")).sendKeys("33");
		
	}

}
