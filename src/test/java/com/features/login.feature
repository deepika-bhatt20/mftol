@Reg
Feature: Login functionality 
Background: given  user is on application



@smoke
Scenario: verify login functionality with valid details
When user enter username and password 
And user click on login button
Then Validate user is sucessfully loggedIn 
