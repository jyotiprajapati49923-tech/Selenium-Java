Feature: To test the ATM Cash Withdraw
Background:
Given "John" has 1000 dollar in account
And ATM machine has currency
When "John" request for 200 dollar

Scenario: To test the Cash Withdraw when the user has enough balance
Then ATM machine should dispense 200 dollar
And new balance should be 800 dollar

Scenario: To test the Cash Withdraw when the user does not have enough balance
Then ATM machine should give error message
And new balance should be 100 dollar