Feature: For Used cars in Chennai, extract all the popular models in a List

Scenario: Find used cars in Chennai
Given the user is on the ZigWheels homepage
When the user hovers over "MORE" and clicks on "Used Cars"
And selects "Chennai" from the used car cities
Then the used cars list for Chennai is printed to the console