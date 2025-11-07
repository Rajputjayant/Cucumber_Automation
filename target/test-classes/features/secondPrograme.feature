
Feature: Application Login
Background:
And launch the browser from congig variables
And hit is on Netbanking landing page

# //Before->Background->Scenario->After




@RegressionTest @NetBanking
Scenario: User Page default login
Given User is on NetBanking landing Page
When User login into application with "user" and password "0986"
Then Home Page is displayed
And Cards are displayed


@SmokeTest @Mortgage
Scenario Outline: User Page default login
Given User is on NetBanking landing Page
When User login into application with "<username>" and password "<password>"
Then Home Page is displayed
And Cards are displayed

Examples:
|username  | password|
|credituser| 12343   |
|debituser | 5678    |

#// partial code move to hooks and partial common move into background

