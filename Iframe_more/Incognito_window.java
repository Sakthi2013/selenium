package Iframe_more;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Incognito_window {

	public static void main(String[] args) throws InterruptedException, IOException {
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--incognito");
		System.setProperty("Webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver d=new ChromeDriver(opt);
		d.get("https://www.reddit.com/r/torrents/comments/1j8r1ah/does_anyone_having_problems_with_ytsmx/");
		Thread.sleep(3000);
		


		d.get("https://openai.com/");
		
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,1550)");
		
		File sr=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);                           //line no:20,21 is the main syntax for 
		FileUtils.copyFile(sr, new File("C:\\\\Users\\\\GUEST 1\\\\Desktop\\Rough\\test.png"));
		

	}

}
