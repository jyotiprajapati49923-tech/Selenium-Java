Feature: To test the Google Home Page

Scenario Outline: Search functionality
Given I am on google home page
When I type <SearchKeyword> in the search textbox
And click on the button
Then the title of page should contain <SearchKeyword>
Examples:
|SearchKeyword|
|India        |
|Japan        |
|Pakistan     |

Scenario: Gmail Link
Given I am on the google home page
When I click on Gmail link
Then the title of the page should contain Gmail