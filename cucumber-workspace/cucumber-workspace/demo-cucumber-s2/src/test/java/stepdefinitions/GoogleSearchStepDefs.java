package stepdefinitions;

import static org.junit.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import business.logic.SharedSteps;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class GoogleSearchStepDefs {
	
	WebDriver driver;
    SharedSteps st = new SharedSteps();
    
	@Given("^I am on google home page$")
	public void i_am_on_google_home_page() throws Throwable {
	   driver = st.getDriver();
	   driver.get("https://www.google.com/");
	}

	@When("^I type (\\w+) in the search textbox$")
	public void i_type_in_the_search_textbox(String searchText) throws Throwable {
	    driver.findElement(By.name("q")).sendKeys(searchText);
	    
	}

	@When("^I click on the Search button$")
	public void i_click_on_the_Search_button() throws Throwable {
	   driver.findElement(By.name("btnK")).submit();
	}

	@Then("^Title should contain (\\w+)$")
	public void should_get_results_for_india(String title) throws Throwable {
	    driver.getTitle();
	    WebDriverWait wait = new WebDriverWait(driver, 5);
	    try {
	    wait.until(ExpectedConditions.titleContains(title));
	    }catch(Exception e) {
	    	fail("Title is incorrect..");
	    }
	}
}
