//Used to find elements on a webpage.
package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelementlocatormethod {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		 // Locate the search box using 'name' attribute
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Selenium WebDriver");

        // Locate all links on the page
        System.out.println("Number of links: " + driver.findElements(By.tagName("a")).size());

        //driver.quit();
		

	}

}
