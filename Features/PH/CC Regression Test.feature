@cc
Feature: PH CC Regression Test

  Scenario: User submits CC lead via credit card result page
    Given Open landing page
    When Click on CC CTA button
    And Credit Card result page is displayed
    And User clicks Apply Now button on any credit card in the list
    Then Verify redirect to White Label Form Product

  @cc-partner
  Scenario: User submits CITI CC lead via CC partner page
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks Footer on "All Providers"
    And User clicks on partner "Credit Card" logo "Citibank" on Partners Page
    And User clicks on Compare Now button on CC partner page
    And User clicks Apply Now button on any credit card from the list at the bottom of the page
    Then Verify redirect to White Label Form Product

  @cc-partner
  Scenario: User submit Maybank CC lead via CC partner page
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks Footer on "All Providers"
    And User clicks on partner "Credit Card" logo "Maybank" on Partners Page
    And User clicks on Compare Now button on CC partner page
    And User clicks Apply Now button on any credit card from the list at the bottom of the page
    And Personal Information lead form is displayed
    And User enters Personal Information with First Name "TestCCSelenium" and Last Name "PartnerPage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Credit Card application success page is displayed
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"
#    Then Verify redirect to White Label Form Product

  @cc-partner @product-image
  Scenario: User submits Metrobank CC lead in standalone page via product image
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks Footer on "All Providers"
    And User clicks on partner "Credit Card" logo "Metrobank" on Partners Page
    And User clicks on Compare Now button on CC partner page
    And User clicks on any credit card image from the list at the bottom of page
    And CC product page is displayed
    And User clicks on Apply Now on CC product page
    And Personal Information lead form is displayed
    And User enters Personal Information with First Name "TestCCSelenium" and Last Name "StandalonePage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  @cc-partner @product-image
  Scenario: User submits AUB CC lead in standalone page - via Product name
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks Footer on "All Providers"
    And User clicks on partner "Credit Card" logo "AUB" on Partners Page
    And User clicks on Compare Now button on CC partner page
    And User clicks the product name on any credit card from the list at the bottom of page
    And CC product page is displayed
    And User clicks on Apply Now on CC product page
    And Personal Information lead form is displayed
    And User enters Personal Information with First Name "TestCCSelenium" and Last Name "StandalonePage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  #via Result - Product Name
  @run-this
  @product-page @cc-result @product-name
  Scenario: User submits AUB Easy Mastercard CC lead in augmented page via product name
    Given Open landing page
    When Click on CC CTA button
    And Credit Card result page is displayed
    And User Select Category "Show All"
    And User clicks "Asia United Bank (AUB)" in product filter
    And User clicks "AUB Easy Mastercard" Product Name from the credit card list
    And CC product page is displayed
    And User clicks on Apply Now on CC product page
    And Personal Information lead form is displayed
    And User enters Personal Information with First Name "TestCCSelenium" and Last Name "AugmentedPage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  #via Result - Product Image
  @run-this
  @Product-Page @cc-result @product-image
  Scenario: User submits AUB Easy Mastercard CC lead in Augmented page via product image
    Given Open landing page
    When Click on CC CTA button
    And Credit Card result page is displayed
    And User Select Category "Show All"
    And User clicks "Asia United Bank (AUB)" in product filter
    And User clicks "AUB Easy Mastercard" credit card image from credit card list
    #can redirect to detail product page-augmented
    And CC product page is displayed
    And User clicks on Apply Now on CC product page
    And Personal Information lead form is displayed
    And User enters Personal Information with First Name "TestCCSelenium" and Last Name "AugmentedPage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    Then Verify redirect site
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

   @cc-no-product
  Scenario: User submits personal information details in no results found page
    Given Open landing page
    When Click on CC CTA button
    And Credit Card result page is displayed
    And User Select "Up to 120,000" in Annual Income filter
    And User clicks Apply Now button on CC no result page
    And Personal Information lead form is displayed
    And User enters Personal Information with First Name "TestCCSelenium" and Last Name "NoProduct" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    And Credit Card application success page is displayed
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"

  Scenario: User submits another lead via compare again button in CC success page
    Given Open landing page
    When User scrolls to More Menu in Footer
    And User clicks Footer on "All Providers"
    And User clicks on partner "Credit Card" logo "Metrobank" on Partners Page
    And User clicks on Compare Now button on CC partner page
    And User clicks Apply Now button on any credit card from the list at the bottom of the page
    And Personal Information lead form is displayed
    And User enters Personal Information with First Name "TestCCSelenium" and Last Name "PartnerPage" and Email "refapp.automation@gmail.com" and Phone Number "012345678"
    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
    And User clicks on PI submit button
    And Credit Card application success page is displayed
    And User clicks Compare Again button in the success page
    And Credit Card result page is displayed
    And User clicks Apply Now button on any credit card in the list
#    And Personal Information lead form is displayed
#    And User enters Personal Information with First Name "TestCCSelenium" and Last Name "ResultPage" and Email "mmxqatest@gmail.com" and Phone Number "001234567"
#    And User checks I Agree to Terms and Conditions and Privacy Policy and I Consent to Moneymax to call me for their marketing offers
#    And User clicks on PI submit button
#    Then Verify redirect site
    Then Verify redirect to White Label Form Product
    And User checks receive email in inbox with username "refapp.automation@gmail.com" and password "refapp123"


