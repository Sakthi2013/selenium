package demo;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Download_Upload {

	public static void main(String[] args) throws InterruptedException {
	   System.setProperty("Webdriver.chrome.driver","C:\\Chrome Path\\chromedriver.exe");
	   WebDriver d=new ChromeDriver();
//	   d.navigate().to("https://formstone.it/components/upload/demo/");
//	   d.manage().window().maximize();
//       Thread.sleep(3000);
//	   WebElement up=d.findElement(By.xpath("//*[@id=\"example-2\"]/form/div[1]/div"));
//	   up.click();
//       Thread.sleep(8000);
//	   up.sendKeys("C:\\Users\\GUEST 1\\Music\\New Text Document.txt");
//	   Thread.sleep(3000);
//	   d.close();
	   
	   d.navigate().to("https://demoqa.com/upload-download");
	   d.manage().window().maximize();
	   Thread.sleep(3000);
	   WebElement dw=d.findElement(By.xpath("//*[@id=\"downloadButton\"]"));
	   Thread.sleep(3000);
	   dw.click();
	   File ch=new File("C:\\Users\\GUEST 1\\Downloads");
	  File[] allfile= ch.listFiles();
	  for (File file : allfile) {
		  if(file.equals("sampleFile.jpeg")) {
			  System.out.println("yes");
			  break;
		  }
		
	}
	//  d.close();
	   
	   
	   
	   
	   //C:\Users\GUEST 1\Downloads
	   
//	   d.navigate().to("https://demoqa.com/upload-download");
//	   d.manage().window().maximize();
//	   Thread.sleep(4000);
//	   WebElement up1=d.findElement(By.xpath("//*[@id=\"uploadFile\"]"));
//	   up1.sendKeys("C:\\Users\\GUEST 1\\Music\\New Text Document.txt");
//	   Thread.sleep(5000);
//	   d.close();
////	   

	}

}
