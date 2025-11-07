
Feature: Application Login
Background:
Given setup the entries in database 
And launch the browser from congig variables
And hit is on Netbanking landing page


@RegressionTest 
Scenario: Admin Page default login
  
Given User is on NetBanking landing Page
When User login into application with "admin" and password 1234
Then Home Page is displayed
And Cards are displayed

#Reusable

@MobileTest
Scenario: User Page default login
Given User is on NetBanking landing Page
When User login into application with "user" and password "0986"
Then Home Page is displayed
And Cards are displayed

@SmokeTest
Scenario Outline: User Page default login
Given User is on NetBanking landing Page
When User login into application with "<username>" and password "<password>"
Then Home Page is displayed
And Cards are displayed

Examples:
|username  | password|
|credituser| 12343   |
|debituser | 5678    |


@SmokeTest @RegressionTest
Scenario: User Page default login
  
Given User is Practise landing Page
When User Signup into application 
| rahul |
| shetty|
|contact@gamil.com|
|12345566|
Then Home Page is displayed
And Cards are displayed

