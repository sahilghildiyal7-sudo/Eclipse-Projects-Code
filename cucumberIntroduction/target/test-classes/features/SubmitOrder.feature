Feature: Purchase item from ecommerce website  
   
Background: 
Given I landed on ecommerce website page

  Scenario Outline: Positive test for submitting order  
    Given Logged in with username <username> and password <password>  
    When  i add product <productname> in cart
    And Checkout <productname> and submit the order  
    Then "THANKYOU FOR THE ORDER." message shown on confirmation page 

    Examples:  
      | username                  | password   |  productname   |
      | sahilghildiyal7@gmail.com | Sahil@1234 |  ZARA COAT 3   |
     
