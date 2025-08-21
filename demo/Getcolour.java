package demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getcolour {

	public static void main(String[] args) {
	System.setProperty("wedriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
	WebDriver d=new ChromeDriver();
	d.get("https://buttonbuddy.dev/");
	WebElement colourbut=d.findElement(By.xpath("//*[@id='intro']/article/section[1]/span"));
	// Get Colour
	String color=colourbut.getCssValue("background");
	System.out.println(color);
    // Get Co-ordinates
	Point p=colourbut.getLocation();
	int Xaxis=p.getX();
	int Yaxis=p.getY();
	System.out.println("x-value is"+Xaxis +"y-value is"+ Yaxis);
	// Get Dimension
	int height =colourbut.getSize().getHeight();
	int width=colourbut.getSize().getWidth();
	System.out.println("Size is"+height+"Width is"+width);
	d.quit();
	

	}

}
