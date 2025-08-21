package Iframe_more;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

public class webtable {

	public static void main(String[] args) throws InterruptedException {
//		System.setProperty("webdriver.chrome.chromedriver","C:\\Chrome Path\\chromedriver.exe");
//		WebDriver wd=new ChromeDriver();
//		wd.get("https://cosmocode.io/automation-practice-webtable/");
//		wd.manage().window().maximize();
//	    List col = wd.findElements(By.xpath("//*[@id=\"countries\"]/tbody/tr[1]/td")); 
//		System.out.println("No of col is :"+ col.size());   //Note here Find Elements we used not element
//		List row =wd.findElements(By.xpath("//*[@id=\"countries\"]/tbody/tr/td[1]"));
//		System.out.println("No of Row is :"+ row.size());
//		List cells =wd.findElements(By.xpath("//*[@id=\"countries\"]/tbody/tr/td"));
//		System.out.println("No of cells :"+cells.size());
//		//WebElement cl=wd.findElement(By.xpath("//*[@id=\\\"countries\\\"]/tbody/tr[\" + i + \"]/td[0]"));
//		//cl.click();
//		for (int i=2;i<15;i++) {
//			WebElement cl=wd.findElement(By.xpath("//*[@id=\"countries\"]/tbody/tr[" + i + "]/td[1]/input"));
//			cl.click();
//			Thread.sleep(1000);
//			}

//	}////*[@id="countries"]/tbody/tr[2]/td[1]/input,//*[@id="countries"]/tbody/tr[3]/td[1]/input,
	//*[@id="countries"]/tbody/tr[2]/td[1]/input
	////*[@id="countries"]/tbody/tr[3]/td[1]/input
	      System.setProperty("webdriver.chrome.chromedriver","C:\\Chrome Path\\chromedriver.exe");
	      WebDriver driver=new ChromeDriver();
	      driver.navigate().to("https://practice.expandtesting.com/dynamic-table");
	      List<WebElement> Row=driver.findElements(By.xpath("//*[@id=\"core\"]/div/div/div[2]/div/div[2]/table/tbody/tr/td[1]"));
	      List<WebElement> Col=driver.findElements(By.xpath("//*[@id=\"core\"]/div/div/div[2]/div/div[2]/table/tbody/tr[1]/td"));
	     for(int i=0;i<Row.size();i++) {
	    	 if()
	    	 System.out.println(Row.get(i).getText());
	     }
         
	}	
}
