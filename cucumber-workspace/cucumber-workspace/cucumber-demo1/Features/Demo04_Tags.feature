Feature: Testing the ecommerce website

@SmokeTest
Scenario: To test the registration
Given User is on the registration page

@SmokeTest @SystemTest
Scenario: To test the login
Given User is on the login page

@SystemTest
Scenario: To test the select product
Given User is on the select product page

@SystemTest
Scenario: To test the payment using debit card
Given User is on the debit card payment page

@SystemTest
Scenario: To test the payment using credit card
Given User is on the credit card payment page

@SystemTest
Scenario: To test the payment using paytm
Given User is on the paytm payment page

