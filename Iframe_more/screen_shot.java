package Iframe_more;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class screen_shot {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("weddriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
		WebDriver wd=new ChromeDriver();
		wd.navigate().to("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=14449109939336264248&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9148906&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		wd.manage().window().maximize();
		Thread.sleep(2500);
		File sr=((TakesScreenshot)wd).getScreenshotAs(OutputType.FILE);                           //line no:20,21 is the main syntax for 
		FileUtils.copyFile(sr, new File("C:\\\\Users\\\\GUEST 1\\\\Desktop\\Rough\\test.png"));   // screen shot taken before it download 
		wd.close();                                                                               // file utils jar
		
		
		
		

	}

}
