package com.test.step.definitions;

import cucumber.api.java.en.Given;

public class Demo04_TagsStepDefs {
	
	@Given("^User is on the registration page$")
	public void user_is_on_the_registration_page() throws Throwable {
	    System.out.println("1. Registration page");
	}

	@Given("^User is on the login page$")
	public void user_is_on_the_login_page() throws Throwable {
		System.out.println("2. Login page");
	}

	@Given("^User is on the select product page$")
	public void user_is_on_the_select_product_page() throws Throwable {
		System.out.println("3. Select product");
	}

	@Given("^User is on the debit card payment page$")
	public void user_is_on_the_debit_card_payment_page() throws Throwable {
		System.out.println("4. Payment using debit card");
	}

	@Given("^User is on the credit card payment page$")
	public void user_is_on_the_credit_card_payment_page() throws Throwable {
		System.out.println("5. Payment using credit card");
	}

	@Given("^User is on the paytm payment page$")
	public void user_is_on_the_paytm_payment_page() throws Throwable {
		System.out.println("6. Payment using paytm");
	}

}
