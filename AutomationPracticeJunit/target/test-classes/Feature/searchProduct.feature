Feature: Search and place the order of the product

#Scenario: Search experience for product search and in both home and offers page

#Given User is on GreenCart Landing Page
#When user searched with ShortName "Tom" and extracted actual name of product
#Then user searched for "Tom" shortname in offers page 
#And validate the product name in offers page matches with landing page


#Scenario Outline using for parameterization
@OffersPage
Scenario Outline: Search experience for product search and in both home and offers page

Given User is on GreenCart Landing Page
When user searched with ShortName <Name> and extracted actual name of product
Then user searched for <Name> shortname in offers page 
And validate the product name in offers page matches with landing page
Examples:
| Name |
| Tom  |
| Beet |
