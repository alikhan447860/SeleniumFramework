@tag
Feature: Purcchase the order from  Ecommerce Website
   I want to use this template  for my feature file
   
   Background:
   Given I am on the Ecommerce website

   @tag2
   Scenario Outline: Positive Test of Submitting the order
      Given Logged in with username "<name>" and password "<password>"
      When I add product "<productName>" to cart
      And checkout "<productName>" and submit the order
      Then I should see the confirmation message "THANKYOU FOR THE ORDER."
      
      Examples:
         | name                 | password  | productName |
         |khanali6068@gmail.com | Ali@12345 | ZARA COAT 3 |
  