Feature:OrangeHRM Logo
  Scenario: Logo present on OrangeHRM homepage
    Given I launch Chrome browser
    When I open orangeHRM homepage
    Then I verify that the logo is present on page
    And close browser