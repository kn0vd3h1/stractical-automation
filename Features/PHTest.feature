Feature: PH General Regression Test

  #----------Non-Trailing slash url----------#
  @ignore-this
  Scenario Outline: Check the Non-Trailing Slash moneymax url
    Given Open the browser
    When visit "<trailing-url>" on the address bar
    Then Verify the url will display "<non-trailing-url>" on the address bar of the destination page
    Examples:
      | trailing-url                             | non-trailing-url                        |
      | https://moneymax.dev.cag.codes/          | https://moneymax.dev.cag.codes          |
      | https://moneymax.dev.cag.codes/articles/ | https://moneymax.dev.cag.codes/articles |

  @dataFile:resources/data/test_data.csv
  Scenario: Test subscribe with a new valid email and existing email with external data
    Given Open the CI Product page
    When Scroll down into Stay with us section
    And Input the email '${email}'
    And Click on OK CTA
    Then Verify '${verification_message}' message displayed after submit

#  Scenario: Test
#    Given My test
#    When Do the test
#    Then Verify the test result