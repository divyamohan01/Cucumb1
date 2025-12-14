Feature: Login with valid fucntionality 
Scenario: Check the the login functionality
Given User navigate to Home Page
When User enters the valid username "Samplet1@gmail.com" and password "Divya@1997"
And  User able to click the login button
Then User redirected to my account page
