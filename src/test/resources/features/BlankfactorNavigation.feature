Feature: Blankfactor site navigation

  Scenario: Navigate and validate Retirement & Wealth flow
    Given I open the Blankfactor home page
    And I accept the cookie policy if present
    When I open the "Industries" menu and go to "Retirement and Wealth"
    And I scroll to the Powering innovation in retirement services section
    And I capture the text from the 3rd tile in that section
    And I scroll to the bottom and click "Let's get started"
    Then the page URL should contain "contact" or "get-started"
    And the page title should not be empty
    And I print the page title
