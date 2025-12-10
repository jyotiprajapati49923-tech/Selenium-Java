package step.definition;

import java.util.List;
import java.util.Map;

import business.logic.ExcelReader;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Demo07_Login_Step_Defs {

	@Given("^I am on login page of demo site$")
	public void i_am_on_login_page_of_demo_site() throws Throwable {
	    System.out.println("Given...");
	}

	@When("^I enter following test data from the file \"([^\"]*)\"$")
	public void i_enter_following_test_data_from_the_file(String path) throws Throwable {
		ExcelReader e = new ExcelReader();
		List<Map<String, String>> list = e.readExcel(path);
		for(int i=0; i<list.size(); i++) { 
			System.out.println("Username: "+list.get(i).get("username"));
			System.out.println("Password: "+list.get(i).get("password"));
		}
	}

	@Then("^I must be login successfully$")
	public void i_must_be_login_successfully() throws Throwable {
	    System.out.println("Login successfully");
	}
}
