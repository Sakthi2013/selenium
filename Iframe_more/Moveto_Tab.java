package Iframe_more;

import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Moveto_Tab extends Incognito_window {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver();
		d.get("https://login.yahoo.com/"); //get(0)
		Thread.sleep(3000);
		
		((JavascriptExecutor)d).executeScript("window.open()");
		ArrayList<String> tab2=new ArrayList<String>(d.getWindowHandles());
		d.switchTo().window(tab2.get(1));
		d.get("https://openai.com/");
		
		((JavascriptExecutor)d).executeScript("window.open()");
		ArrayList<String> tab3=new ArrayList<String>(d.getWindowHandles());
		d.switchTo().window(tab3.get(2));
		d.get("https://www.geeksforgeeks.org/");
		
//		ChromeOptions opt=new ChromeOptions();
//		opt.addArguments("--incognito");
//		WebDriver d1=new ChromeDriver(opt);
//		ArrayList<String> tab4=new ArrayList<String>();
//		d1.switchTo().window(tab4.get(0));
//		d1.get("https://www.reddit.com/r/torrents/comments/1j8r1ah/does_anyone_having_problems_with_ytsmx/");

		((JavascriptExecutor)d).executeScript("window.open()");
		ArrayList<String> tab5=new ArrayList<String>(d.getWindowHandles());
		d.switchTo().window(tab3.get(0));
		
		
		
		
		
	}

}
