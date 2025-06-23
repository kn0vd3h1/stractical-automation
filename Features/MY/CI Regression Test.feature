@ci
Feature: BDD comparehero.my Car Insurance Page

  Scenario: Load comparehero Car Insurance Page
    Given Open landing page
#    When Navigate to CI CTA button, verify NEW icon is display
    When Click on CI CTA button
    Then Verify the Car Insurance page is displayed with title "Best Car Insurance in Malaysia"

  Scenario: Load comparehero Car Insurance Page with url
    Given Open the browser
    When Visits CI page url "/car-insurance"
    Then Verify the Car Insurance page is displayed with title "Best Car Insurance in Malaysia"

  Scenario: Load comparehero Car Insurance Page via Navigation bar
    Given Open landing page
    When Hover over "Insurance" on the Navigation bar
    And Click on "Car Insurance" in the dropdown menu that appears
    Then Verify the Car Insurance page is displayed with title "Best Car Insurance in Malaysia"

#  New scenarios for CI update (Allianz)
#  Scenario: Verify lead submission for (Allianz)
#    Given Open Car Insurance page
#    When Click top Allianz icon and scroll into Car Insurance provider results section
#    And Click Apply Now CTA on Allianz Comprehensive Motor Insurance
#    And Verify the Car Insurance Application page is displayed
#    And Enter the CI application form: Full Name "Test Automation Allianz CI", Phone Number "0123456789", Email "refapp.automation@gmail.com"
#    And User enters application form with Postcode "62391"
#    And Click "Yes" on the question Do you want to include road tax
#    And Select I agree to the Terms & Conditions and Privacy Policy
#    And Select Subscribe to our weekly newsletter
#    And Click on Submit CTA
#    And Verify the Thank you for applying page is displayed
#    Then Verify the redirection to provider page URL
#    Redirect URL to Allianz: https://getquote.allianz.com.my/motor-online/?utm_source=COMHERO

  Scenario: Verify view more content for CI landing page (Allianz)
    Given Open Car Insurance page
    When Click top Allianz icon and scroll into Car Insurance provider results section
    And Verify the car insurance provider information is correct:
      | Additional Free Driver |
      | Unlimited Towing       |
      | Why Allianz            |
    And click view more to expand and verify details
      | Details                                                      |
      | Allianz Road Rangers.                                        |
      | As fast as 10 minutes claims approval for Own Damage claims. |
      | 24-hour emergency towing.                                    |
    And verify Add ons
      | Add Ons                                                                                                                                                |
      | E-Hailing cover (1 year coverage for e-hailing activities such as Grab).                                                                               |
      | Flood.                                                                                                                                                 |
      | Windscreen damage.                                                                                                                                     |
      | Enhanced Road Warrior (covers extra PA, unlimited towing, compassionate cover).                                                                        |
      | Compensation for Assessed Repair Time (covers loss of use of the vehicle).                                                                             |
      | Legal liabilities to passengers (covers against legal liabilities sought by passenger against you in the event of an accident due to your negligence). |
      | Legal liabilities of passengers (protects against third party claims against you for the action of passengers).                                        |
    And Ensure and verify Policy details button are clickable
    And Ensure and verify Product disclosure button are clickable

#  New scenarios for CI update (Zurich)
#  Scenario: Verify lead submission for (Zurich)
#    Given Open Car Insurance page
#    When Click top Zurich icon and scroll into Car Insurance provider results section
#    And Click Apply Now CTA on Zurich Comprehensive Motor Takaful
#    And Verify the Car Insurance Application page is displayed
#    And Enter the CI application form: Full Name "Test Automation Zurich CI", Phone Number "0123456789", Email "refapp.automation@gmail.com"
#    And User enters application form with Postcode "62391"
#    And Click "No" on the question Do you want to include road tax
#    And Select I agree to the Terms & Conditions and Privacy Policy
#    And Untick Subscribe to our weekly newsletter
#    And Click on Submit CTA
#    And Verify the Thank you for applying page is displayed
#    Then Verify the redirection to provider page URL
#    Redirect URL to Zurich: https://egms.zurich.com.my/zmotor/takaful/agent?token=EC521910-C85E-43DE-9B12-811719B6185C

  Scenario: Verify view more content for CI landing page (Zurich)
    Given Open Car Insurance page
    When Click top Zurich icon and scroll into Car Insurance provider results section
    And Verify the Zurich car insurance provider information is correct:
      | Unlimited                          |
      | Up to 150km                        |
      | Free 24 hour Claim Assistance      |
    And click view more Zurich to expand and verify details
      | Details                             |
      | Free 24-hour towing.                |
      | Free All Additional Named Drivers.  |
      | Free 24 hour Claim Assistance       |
    And verify Add ons Zurich
      | Add Ons                                                                                                                                                 |
      | Windscreen damage.                                                                                                                                      |
      | Passenger Liability Cover.                                                                                                                              |
      | Damage arising from flood and landslide.                                                                                                                |
      | Damage arising from strike, riot and civil commotion.                                                                                                   |
      | Key replacement.                                                                                                                                        |
      | Temporary courtesy car cover.                                                                                                                           |
      | Waiver of betterment.                                                                                                                                 |
      | This list is non-exhaustive. Please refer to the certificate contract for full list of coverage and optional benefits available under this certificate. |
    And Ensure and verify Private car certification button are clickable
    And Ensure and verify Zurich Product disclosure button are clickable

  Scenario: Verify the Call center button are clickable
    Given Open Car Insurance page
    When Scroll into Any questions section
    And Click on Call center button
    Then Ensure Call center button behaves as telephone link

#  Scenario: FAQ section are displayed and works properly
#    Given Open Car Insurance page
#    When Scroll into FAQ section
#    And Click on any question
#    Then Verify the Answers to the Questions will appear
