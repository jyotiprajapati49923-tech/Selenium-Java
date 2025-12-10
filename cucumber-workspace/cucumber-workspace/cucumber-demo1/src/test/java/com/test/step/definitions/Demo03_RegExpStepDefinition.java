package com.test.step.definitions;

import cucumber.api.java.en.Given;

public class Demo03_RegExpStepDefinition {

	@Given("^I am learning cucumber$")
	public void m1() {
		System.out.println("Learning cucumber");
	}
	
	@Given("^Sandeep lucky number is (\\d+)$")
	public void m2(int num) {
		System.out.println("Sandeep lucky number is "+num);
	}
	
	@Given("^I enter username \"([^\"]*)\"$")
	public void m3(String username) {
		System.out.println("Username is "+username);
	}
	
	@Given("^I have a (dog|cat|elephant)$")
	public void m4(String animal) {
		System.out.println("I have a: "+animal);
	}
	
}
