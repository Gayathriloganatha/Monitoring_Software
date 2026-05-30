Feature: Login Functionality

  Scenario Outline: Successful login with valid credentials

    Given User launch the Axion Url
    When User enter "<username>" and "<password>"
    And user click on signin button
    Then User should navigate to homepage

    Examples:
      | username | password |
      | username | password |