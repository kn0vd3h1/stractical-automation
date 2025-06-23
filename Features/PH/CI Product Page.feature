@ci
Feature: PH CI Standalone Product Page - with new journey
  
  Scenario: Load Car Insurance Product Page Standalone
    Given Open landing page
    When Click on CI CTA button
    And Verify CI page displayed
    And Click on any logo on Top Insurance Companies in Philippines: bar
    Then Verify CI Product page displayed

    #a
  Scenario: Car Insurance submission - Get Quote CTA
    Given Open the CI Product page
    When Click on Get Quote CTA
    And Verify pop up form appearance
    And Through dropdown, Enter your car details: "Toyota", "Camry", "2017", "G 2.5L Gas A/T FWD Sedan 5-Seater Black Metallic", and "Private"
    And Click on Next CTA
    And Enter Personal Information: First Name "Test", Last Name "Ci Bdd Automation", Email "refapp.automation@gmail.com", and Phone Number "0987654321"
    And Select I Agree to the Terms and Conditions and Privacy Policy
    And Select I would like to receive updates on exclusive offers, rewards, and the latest info about products and services from Moneyguru Philippines Corporation through phone, email, and other electronic means.
    And Click on Next CTA
    And Verify the Car Information Details Verification
    And Click Apply button on Car Details information
    Then Verify for the Thank you for applying displayed
    And Click on Close CTA
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

    #a
  Scenario: Car Insurance submission - Get Quote CTA sticky bar
    Given Open the CI Product page
    When Scroll down until sticky bar appears
    And Click on Get Quote CTA on Sticky bar
    And Verify pop up form appearance
    And Through dropdown, Enter your car details: "Toyota", "Camry", "2017", "G 2.5L Gas A/T FWD Sedan 5-Seater Black Metallic", and "Grab/TNVS"
    And Click on Next CTA
    And Enter Personal Information: First Name "Test", Last Name "Ci Bdd Automation", Email "refapp.automation@gmail.com", and Phone Number "0987654321"
    And Select I Agree to the Terms and Conditions and Privacy Policy
    And Select I would like to receive updates on exclusive offers, rewards, and the latest info about products and services from Moneyguru Philippines Corporation through phone, email, and other electronic means.
    And Click on Next CTA
    And Verify the Car Information Details Verification
    And Click Apply button on Car Details information
    Then Verify for the Thank you for applying displayed
    And Click on Close CTA
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: Car Insurance submission - Compare Now CTA
    Given Open the CI Product page
    When Scroll down into Is this the right product for you?
    And Click on Compare Now CTA
    And Verify Car Information Page
    And Through dropdown, Enter your car details: "Toyota", "Avanza", "2017", and "E 1.3L Gas A/T RWD MPV 7-Seater"
    And Enter your car usage information by selecting "Other" as What is the primary use of your car?
    And Click on Get Results CTA
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "Test" and Last Name "Ci Bdd Automation" and Email "refapp.automation@gmail.com" and Phone Number "0987654321"
    And Select I Agree to the Terms and Conditions and Privacy Policy
    And Select I would like to receive updates on exclusive offers, rewards, and the latest info about products and services from Moneyguru Philippines Corporation through phone, email, and other electronic means.
    And User clicks on PI submit button
    And Wait until PI form disappear
    And Click Apply button on empty car insurance result page
    Then Verify CI application success page displayed
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: Subscribe with a new valid email and existing email
    Given Open the CI Product page
    When Scroll down into Stay with us section
    And Input the email "testph_1242384ci@mail.com"
    And Click on OK CTA
    And Verify "Thank you for subscribing!" message displayed after submit
    And Input the email "testph_1242384ci@mail.com"
    And Click on OK CTA
    And Verify "Looks like you have already subscribed with us" message displayed after submit

  Scenario: Verify the Related Product are clickable via image product
    Given Open the CI Product page
    When Scroll into Related Products
    And Clicks image on any related product
    Then Verify it can navigate properly to the related product

  Scenario: Verify the Related Product are clickable via Name product
    Given Open the CI Product page
    When Scroll into Related Products
    And Clicks name on any related product
    Then Verify it can navigate properly to the related product
