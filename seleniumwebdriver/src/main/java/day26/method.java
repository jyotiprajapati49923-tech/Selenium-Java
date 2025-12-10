package day26;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class method {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		//get current title
		System.out.println("Title: " +driver.getTitle());   //Title: Google

		//get current url
		System.out.println("Current url : " +driver.getCurrentUrl());  //Current url : https://www.google.com/
		
		//get page source
		System.out.println("Page source length: "+driver.getPageSource());
		
		
		driver.close();
		
		driver.quit();
		
		
		

	}

}
