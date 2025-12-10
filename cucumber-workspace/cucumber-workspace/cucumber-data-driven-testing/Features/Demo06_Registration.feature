Feature: To test the Registration

Scenario: To test the Registration with valid data
Given I am on reg page of demo site
When I give following test data
|Name|Password   |Confirm Pwd|Phone Number|Email Id     |
|John|password123|password123|12345       |test@test.com|
|Dohn|password123|password123|12345       |test@test.com|
Then I must be able to register successfully

