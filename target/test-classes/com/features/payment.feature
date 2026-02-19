Feature: payment functionality

@test
Scenario: verify user is able to place an order
When user enter username and password 
And user click on login button
When user add product into the basket
And user navigate to checkout
And user enter firstname "test" lastname "Automation" and postalcode "12345"
And userplace an order
Then validate the sauce message "Thank you for your order!"