package com.test.step.definitions;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Demo02_ATMCashWithDraw_StepDefs {

	@Given("^\"([^\"]*)\" has (\\d+) dollar in account$")
	public void has_dollar_in_account(String accountHolder, int balance) throws Throwable {
	    System.out.println(accountHolder+" has "+balance+" Dollars");
	}

	@Given("^ATM machine has currency$")
	public void atm_machine_has_currency() throws Throwable {
	    System.out.println("ATM Machine has currency");
	}

	@When("^\"([^\"]*)\" request for (\\d+) dollar$")
	public void request_for_dollar(String accountHolder, int balance) throws Throwable {
	    System.out.println(accountHolder+" requested to withdraw "+balance+" Dollars");
	}

	@Then("^ATM machine should dispense (\\d+) dollar$")
	public void atm_machine_should_dispense_dollar(int dispensedAmount) throws Throwable {
	    System.out.println("Dispensed Amount: "+dispensedAmount);
	}

	@Then("^new balance should be (\\d+) dollar$")
	public void new_balance_should_be_dollar(int remainingBalance) throws Throwable {
	    System.out.println("Remaining Balance: "+remainingBalance);
	}

	@Then("^ATM machine should give error message$")
	public void atm_machine_should_give_error_message() throws Throwable {
	    System.out.println("Something went wrong");
	}
}
