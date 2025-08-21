package Iframe_more;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class gpt_check {

	public static void main(String[] args) {
		  System.setProperty("webdriver.chrome.driver", "C:\\Chrome Path\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();

	        try {
	            // Maximize window and set timeouts
	            driver.manage().window().maximize();
	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	            // Navigate to Flipkart
	            driver.get("https://www.flipkart.com");

	            // Wait and find the login button in the header
	            WebElement loginButton = driver.findElement(By.xpath("//a[contains(text(), 'Login')]"));

	            // Check if it's displayed and enabled
	            if (loginButton.isDisplayed() && loginButton.isEnabled()) {
	                System.out.println("✅ Login button is present and clickable.");

	                // Click on it
	                loginButton.click();
	                System.out.println("🔄 Clicked on Login button.");
	            } else {
	                System.out.println("❌ Login button is not clickable.");
	            }

	        } catch (Exception e) {
	            System.out.println("⚠️ Error occurred: " + e.getMessage());
	        } finally {
	            // Cleanup
	            driver.quit();
	        }
	    }
//Asked in chatGPT: can you write a script for java-selenium to check www.flipkart.com login button	

	}


