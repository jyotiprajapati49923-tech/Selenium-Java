package step.definition;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Demo05_ATMCashWithdraw_StepDefs {

	@Given("^(\\w+) has (\\d+) dollar in account$")
	public void john_has_dollar_in_account(String name, int balance) throws Throwable {
	   System.out.println("Name: "+name+" having balance amount: "+balance);
	}

	@Given("^ATM machine has currency$")
	public void atm_machine_has_currency() throws Throwable {
	    
	}

	@When("^(\\w+) request for (\\d+) dollar$")
	public void john_request_for_dollar(String name, int withdrawAmt) throws Throwable {
		System.out.println("Name: "+name+" withdraw amount: "+withdrawAmt);
	}

	@Then("^ATM machine should dispense (\\d+) dollar$")
	public void atm_machine_should_dispense_dollar(int dispenseAmount) throws Throwable {
	    System.out.println("Dispensed Amount: "+dispenseAmount);
	}

	@Then("^new balance should be (\\d+) dollar$")
	public void new_balance_should_be_dollar(int newBalance) throws Throwable {
	   System.out.println("New Balance: "+newBalance);
	}
}
