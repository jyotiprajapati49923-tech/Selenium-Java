Feature: To test the ATM Cash Withdraw

Scenario Outline: To test the Cash Withdraw when the user has enough balance
Given <accountHolder> has <accountBalance> dollar in account
And ATM machine has currency
When <accountHolder> request for <requestAmt> dollar
Then ATM machine should dispense <requestAmt> dollar
And new balance should be <remainingBalance> dollar
Examples:
|accountHolder| |accountBalance| |requestAmt| |remainingBalance|
|John         | |1000          | |200       | |800             |
|Sita         | |1000          | |400       | |600             |
|Kary         | |1600          | |700       | |900             |

