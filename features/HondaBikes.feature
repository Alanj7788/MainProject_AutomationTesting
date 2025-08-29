
Feature: Display Upcoming Honda Bikes Under 4 Lakh
Scenario: Find and display upcoming Honda bikes under 4 Lakh
 	Given verify it is home page
 	When I click on the "New Bikes" section
 	And I click on the "Upcoming" bikes section
 	And I click on "All Upcoming Bikes"
 	And I click on "Honda" bikes
 	Then I should see the details of all bikes (name,price,expected launch date) priced less than 400000
