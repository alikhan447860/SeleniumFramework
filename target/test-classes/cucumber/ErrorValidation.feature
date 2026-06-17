@tag
Feature: Error Validation
       I want to use this template  for my feature file
       
   @errorval
   Scenario Outline: Negative Test of Submitting the order
      Given I am on the Ecommerce website
      Given Logged in with username "<name>" and password "<password>"
      Then "Incorrect email or password." message should be displayed
      
      Examples:
         | name                 | password
         |khanali555@gmail.com  | ali@222
