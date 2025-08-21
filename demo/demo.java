package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
	WebDriver d=new ChromeDriver();
	d.get("https://www.google.com/");

	}

}
