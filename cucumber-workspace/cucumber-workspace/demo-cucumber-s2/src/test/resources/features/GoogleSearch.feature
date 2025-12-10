Feature: Search Functionality
Scenario Outline: To test the Search functionality of Google Page
Given I am on google home page
When I type <SearchKeyword> in the search textbox
And I click on the Search button
Then Title should contain <SearchKeyword>
Examples:
|SearchKeyword|
|India        |
|Japan        |
|Pakistan     |