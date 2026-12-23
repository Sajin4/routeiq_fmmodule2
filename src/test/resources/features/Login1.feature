 Feature: RouteIQ Login
 
  Background:
     Given user is on the RouteIQ login page
    
  Scenario Outline: Login with valid and invalid details
    When user enters organization code "<orgCode>"
    And user enters work email "<email>"
    And user enters password "<password>"
    And user clicks the login button
    Then the user should login & "<expectedResult>" message should be displayed
    
     Examples:
      | orgCode   | email                    | password        | expectedResult            |
      | MAH-LOGIX | testingkiaq@gmail.com | Testing@123456   | Unable to sign in. Please try again.       |
      | MAH-LOGIX | testingteamkiaq@gmail.com | Testing@12    | Unable to sign in. Please try again.      |
      |           | testingteamkiaq@gmail.com | Testing@123456 | Organization code is required|
      | MAH-LOGIX |                          | Testing@123456 | email is not allowed to be empty|
      | MAH-LOGIX | testingteamkiaq@gmail.com |                 | password is not allowed to be empty    |
      |           |                          |                 | Organization code is required   |
      | MAH-LOGIX | testingteamkiaq@gmail.com | Testing@123456 | Login is successful          |
          
   @hubselectnonprimary   
   Scenario: Select a hub and launch the Operations dashboard
    When user logs in with valid credentials
    And user selects the Hub
    And user clicks the Launch Operation Dashboard button
    Then Operations dashboard page should be displayed
    
    @hubselectprimary   
    Scenario: Select a primary hub and launch the Operations dashboard
    When user logs in with valid credentials
    And user selects the pimary Hub
    And user clicks the Launch Operation Dashboard button
    Then Operations dashboard page should be displayed
    
    @Signout
    Scenario: Select a hub and launch the Operations dashboard
    When user logs in with valid credentials
    And user clicks the Sign out button
    Then user should be signed out successfully and the login page should be displayed
    
    
  @forgotPassword 
  Scenario Outline: Reset password using forgot password link
    When user clicks the Forgot password link
    And user is on the Reset your password page
    And user enters reset organization code "<orgCode>"
    And user enters reset work email "<email>"
    And user clicks the Send recovery link button
    Then user should be redirected to Check your email page & "<expectedResult>" message should be displayed
    
     Examples:
      | orgCode   | email                    | expectedResult                |
      |           | testingteamkiaq@gmail.com | Organization code is required |
      | MAH-LOGIX |                          | email is not allowed to be empty |
      |           |                          | Organization code is required |  
      | MAH-LOGIX | testingteam                | please include an @ in the email address |
      | MAH-LOGIX | testingteamkiaq@                | please enter a part following '@' |
      | MAH-LOGIX | testingteamkiaq@gmail.com | Email verified            |

    
    
    
    
      
      
      
    
    
    
    
    
    
    
    
 
 
    