
@tag
Feature: Error validation
   I want to use this template for my feature file



  @ErrorVAlidation
  Scenario Outline: Title of you scenario outline
    Given I landed on Ecommerce Page
    When Logged in with username <name> and password <password>
    Then "Incorrect email or password." message is displayed.

    Examples:
      | name                       | password         | 
      | harish.sukant88@gmail.com  | abc              | 
