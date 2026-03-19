Feature: Crickbuzz autmation to select India
@cricbuzz
Scenario: User is able to select India

Given I launch Crickbuzz
When I go to teams
And I select India
Then I click Stats