Feature: Test Shop Product
	
	Scenario:
		Verify Shop Product flow
		
		Given User is logged in to home page and 
		When user search product
		And add to cart
		And make payment
		Then Order should be submitted successfully.
		