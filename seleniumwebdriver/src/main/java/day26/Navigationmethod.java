package day26;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigationmethod {

	public static void main(String[] args) {
		
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://www.google.com");
	         //Thread.sleep(2000);

	        driver.navigate().to("https://www.wikipedia.org");
	        //Thread.sleep(2000);

	        driver.navigate().back();     // Go back to Google
	        // Thread.sleep(2000);

	        driver.navigate().forward();  // Go forward to Wikipedia
	        //Thread.sleep(2000);

	        driver.navigate().refresh();  // Refresh the page
	        //Thread.sleep(2000);

	        //driver.quit();
	    }
	}
		

	
