
@tag
Feature: Error validation
    I want to use this template for my feature file
    
    Background:
    Given I landed on Ecommerce Page
    
    @tag2
    Scenario Outline: Title of your scenario outline
     Given I landed on Ecommerce Page
     When  Logged in with username <name> and password <password>
     Then  "Incorrect email or password." message is displayed
     
     Examples:
         |  name                |   password        | 
         |  harkumar@gmail.com  |   Manku1234!!     | 