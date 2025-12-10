package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class firstcase {

	public static void main(String[] args) {
		//1)launch the browser
		
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver= new ChromeDriver();
		
		
		//2)openurl
		driver.get("https://demo.opencart.com/" );
		
		
		//3) validate title should be "your store"
		
		String act_title = driver.getTitle();
		
		if(act_title.equals("your store"))
		{
			System.out.println(" test passed");
			
		
		}else {
			System.out.println(" Not passed");
		}
          //close the browser-there are 2 method to clode the browser.
		
		//driver.close();
		//driver.quit();
		}

}
