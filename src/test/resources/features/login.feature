Feature: Login to test website
@cricbuzz
Scenario Outline: Login to the google feature works

Given user launches testing website
And user enters valid "<username>" and "<password>"
And user clicks login button
Then user should see landingpage

Examples:
|username | password |
|student|Password123|