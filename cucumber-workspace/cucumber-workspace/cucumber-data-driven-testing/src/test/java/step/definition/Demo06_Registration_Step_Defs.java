package step.definition;

import java.util.List;
import java.util.Map;

import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Demo06_Registration_Step_Defs {

	@Given("^I am on reg page of demo site$")
	public void i_am_on_reg_page_of_demo_site() throws Throwable {
	    System.out.println("Given part.....");
	}

	@When("^I give following test data$")
	public void i_give_following_test_data(DataTable arg1) throws Throwable {
		   /*List<String> list = arg1.asList(String.class);
		   System.out.println("user name: "+list.get(0));
		   System.out.println("Password: "+list.get(1));
		   System.out.println("Confirm Password: "+list.get(2));
		   System.out.println("Phone no: "+list.get(3));
		   System.out.println("Email: "+list.get(4));*/
		
		   /*List<List<String>> list = arg1.asLists(String.class);
		   for(int i=0; i< list.size(); i++) {
			   System.out.print("| "+list.get(i).get(0)+"| ");
			   System.out.print("| "+list.get(i).get(1)+"| ");
			   System.out.print("| "+list.get(i).get(2)+"| ");
			   System.out.print("| "+list.get(i).get(3)+"| ");
			   System.out.print("| "+list.get(i).get(4)+"| ");
			   System.out.println();
		   }*/
		
		   List<Map<String, String>> list = arg1.asMaps(String.class, String.class);
		   for(int i=0; i< list.size(); i++) {
			   System.out.print("| "+list.get(i).get("Name")+"| ");
			   System.out.print("| "+list.get(i).get("Password")+"| ");
			   System.out.print("| "+list.get(i).get("Confirm Pwd")+"| ");
			   System.out.print("| "+list.get(i).get("Phone Number")+"| ");
			   System.out.print("| "+list.get(i).get("Email Id")+"| ");
			   System.out.println();
		   }
		   
		   
	}

	@Then("^I must be able to register successfully$")
	public void i_must_be_able_to_register_successfully() throws Throwable {
	    System.out.println("Registartion successful");
	}
}
