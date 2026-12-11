

@tag
Feature: Purchase the Order from Ecommerce app

Background:
Given I landed on Ecommerce Page

	@Regression
	Scenario Outline: Positive Test of Submitting the order
	Given Logged with username <email> and password <password>
	When  I add product <productname> to the cart 
	And Checkout <productname> and submit order
	Then "Thankyou for the order." message it displayed on ConfirmPage
	
	Examples:
		| email | password | productname |
		|mitali@gmail.com  | Mitali@2002 | ZARA COAT 3 |
	