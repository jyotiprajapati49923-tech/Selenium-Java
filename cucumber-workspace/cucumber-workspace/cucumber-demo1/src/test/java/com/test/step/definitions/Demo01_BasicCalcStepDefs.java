package com.test.step.definitions;

import com.test.business.logic.Calculator;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import junit.framework.Assert;

public class Demo01_BasicCalcStepDefs {
	
	private Calculator cal;

	@Given("^I have a calculator$")
	public void i_have_a_calculator() throws Throwable {
	    System.out.println("Given Calculator");
	}

	@When("^I give numbers (\\d+) and (\\d+)$")
	public void i_give_numbers_and(int arg1, int arg2) throws Throwable {
	    System.out.println("When Calculation");
	}

	@Then("^I must get sum as (\\d+)$")
	public void i_must_get_sum_as(int arg1) throws Throwable {
	    System.out.println("Then Calculation");
	    cal = new Calculator();
	    int result = cal.sum(40, 60);
	    int expectedResult = arg1;
	    Assert.assertEquals(expectedResult, result);
	}


}
