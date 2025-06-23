@ci
Feature: PH CI Regression Test

  #a
  Scenario: CI Lead Submission until thank you page
    Given Open landing page
    When Click on CI CTA button
    And Click on Get a free quote button on CI landing page
    And Verify Car Information Page
    And Through dropdown, Enter your car details: "Toyota", "Camry", "2017", and "G 2.5L Gas A/T FWD Sedan 5-Seater Black Metallic"
    And Enter your car usage information by selecting "Private" as What is the primary use of your car?
    And Click on Get result button on Car Information Page
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestCISelenium" and Last Name "ResultPage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And Select I Agree to the Terms and Conditions and Privacy Policy
    And Select I would like to receive updates on exclusive offers, rewards, and the latest info about products and services from Moneyguru Philippines Corporation through phone, email, and other electronic means.
    And User clicks on PI submit button
    And Wait until PI form disappear
    And Click Apply Now button on any car insurance list
    Then Verify CI application success page displayed
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  @ci-partner
  Scenario: CI Stronghold Insurance Submission - Partner page
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks Footer on "All Providers"
    And User clicks on partner "Car Insurance" logo "Stronghold Insurance" on Partners Page
    And Verify "Stronghold Insurance" partner page
    And Click on Get Quote button on CI partner page
    And Verify pop up form appearance
    And Through dropdown, Enter your car details: "Toyota", "Avanza", "2019", "G 1.5L Gas A/T RWD MPV 7-Seater", and "Grab/TNVS"
    And Click Next button on Car details form
    And Enter Personal Information: First Name "Test CI", Last Name "BDD Selenium Partner", Email "refapp.automation@gmail.com", and Phone Number "0987654321"
    And Select I Agree to the Terms and Conditions and Privacy Policy
    And Select I would like to receive updates on exclusive offers, rewards, and the latest info about products and services from Moneyguru Philippines Corporation through phone, email, and other electronic means.
#    And Click Next button on PI Form
    And Click on Next CTA
    And Verify the Car Information Details Verification
    And Click Apply button on Car Details information
    Then Verify for the Thank you for applying displayed
    And Click on Close CTA
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

    #a
  Scenario: CI Lead Submission until thank you page - Via megamenu on navigation bar
    Given Open landing page
    When User hovers pointer over "carInsurance" vertical in the navigation bar menu
    And Click on Get a quote submenu
    And Verify Car Information Page
    And Through dropdown, Enter your car details: "Toyota", "Camry", "2017", and "G 2.5L Gas A/T FWD Sedan 5-Seater Black Metallic"
    And Enter your car usage information by selecting "Private" as What is the primary use of your car?
    And Click on Get result button on Car Information Page
    And Verify PI pop up form appearance
    And User enters Personal Information with First Name "TestCISelenium" and Last Name "ResultPageMegamenu" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And Select I Agree to the Terms and Conditions and Privacy Policy
    And Select I would like to receive updates on exclusive offers, rewards, and the latest info about products and services from Moneyguru Philippines Corporation through phone, email, and other electronic means.
    And User clicks on PI submit button
    And Wait until PI form disappear
    And Click Apply Now button on any car insurance list
    Then Verify CI application success page displayed
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  @ci-partner
  Scenario: CI MAPFRE Insular Submission CI - Partner page via CI page
    Given Open Car Insurance page
    When User clicks on partner logo "MAPFRE" on Our partners bar
    And Verify "MAPFRE" partner page
    And Scroll down until sticky bar appears
    And Click on Get Quote CTA on Sticky bar
    And Verify pop up form appearance
    And Through dropdown, Enter your car details: "Toyota", "Avanza", "2018", "G 1.5L Gas M/T RWD MPV 7-Seater", and "Other"
    And Click Next button on Car details form
    And Enter Personal Information: First Name "Test CI Partnerpage", Last Name "BDD Selenium Partner", Email "refapp.automation@gmail.com", and Phone Number "0987654321"
    And Select I Agree to the Terms and Conditions and Privacy Policy
    And Select I would like to receive updates on exclusive offers, rewards, and the latest info about products and services from Moneyguru Philippines Corporation through phone, email, and other electronic means.
    And Click Next button on PI Form
    And Verify the Car Information Details Verification
    And Click Apply button on Car Details information
    Then Verify for the Thank you for applying displayed
    And Click on Close CTA
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: Verify redirection to Claims page via CI navigation drop down menu
    Given Open landing page
    When User hovers pointer over "carInsurance" vertical in the navigation bar menu
    And Click File a claim CI navigation bar sub-option
    Then Claims page is displayed
